package io.github.duckysmacky.modularmovementsrevived.coremod.weaponlib;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraftforge.fml.common.FMLLog;

/**
 * Lean support for weaponlib based mods (Modern Warfare 2.0, 3.0 and Modern Warfare Cubed):
 * moves fired projectiles to the leaned eye position and makes projectile hit tests use the leaned hitbox
 */
public class WeaponlibTransformer implements IClassTransformer {

    private static final String HOOKS = "io/github/duckysmacky/modularmovementsrevived/coremod/ModularMovementsRevivedHooks";
    private static final String BOUNDING_BOX_DESC = "()Lnet/minecraft/util/math/AxisAlignedBB;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }

        switch (transformedName) {
            case "com.vicmatskiv.weaponlib.EntityProjectile":
            case "com.paneedah.weaponlib.EntityProjectile":
                return transformProjectile(basicClass);
            case "com.vicmatskiv.weaponlib.compatibility.Compatibility1_12_2":
                return transformCompatibility(basicClass);
            default:
                return basicClass;
        }
    }

    private static byte[] transformProjectile(byte[] basicClass) {
        ClassNode classNode = read(basicClass);

        for (MethodNode method : classNode.methods) {
            if (method.name.equals("setPositionAndDirection")) {
                insertBeforeReturns(method, classNode.name);
            } else if (method.name.equals("getRayTraceEntities")) {
                redirectBoundingBoxCalls(method);
            }
        }

        FMLLog.log.info("[Transformed:{}]", classNode.name);
        return write(classNode);
    }

    private static byte[] transformCompatibility(byte[] basicClass) {
        ClassNode classNode = read(basicClass);

        for (MethodNode method : classNode.methods) {
            if (method.name.equals("expandEntityBoundingBox")) {
                redirectBoundingBoxCalls(method);
            }
        }

        FMLLog.log.info("[Transformed:{}]", classNode.name);
        return write(classNode);
    }

    private static void insertBeforeReturns(MethodNode method, String owner) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn.getOpcode() != Opcodes.RETURN) {
                continue;
            }

            InsnList list = new InsnList();
            list.add(new VarInsnNode(Opcodes.ALOAD, 0));
            list.add(new VarInsnNode(Opcodes.ALOAD, 0));
            list.add(new FieldInsnNode(Opcodes.GETFIELD, owner, "thrower", "Lnet/minecraft/entity/EntityLivingBase;"));
            list.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "onProjectilePositioned",
                    "(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/EntityLivingBase;)V", false));
            method.instructions.insertBefore(insn, list);
        }
    }

    private static void redirectBoundingBoxCalls(MethodNode method) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn.getOpcode() != Opcodes.INVOKEVIRTUAL) {
                continue;
            }

            MethodInsnNode call = (MethodInsnNode) insn;
            boolean isBoundingBoxGetter = (call.name.equals("func_174813_aQ") || call.name.equals("getEntityBoundingBox"))
                    && call.desc.equals(BOUNDING_BOX_DESC);

            if (isBoundingBoxGetter) {
                method.instructions.set(call, new MethodInsnNode(Opcodes.INVOKESTATIC, HOOKS, "getLeanHitbox",
                        "(Lnet/minecraft/entity/Entity;)Lnet/minecraft/util/math/AxisAlignedBB;", false));
            }
        }
    }

    private static ClassNode read(byte[] basicClass) {
        ClassNode classNode = new ClassNode(Opcodes.ASM5);
        new ClassReader(basicClass).accept(classNode, 0);
        return classNode;
    }

    private static byte[] write(ClassNode classNode) {
        ClassWriter classWriter = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        classNode.accept(classWriter);
        return classWriter.toByteArray();
    }
}
