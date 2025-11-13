package iroak.nobasalt.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class BasaltSoundMixin {
    @Inject(method = "getSoundType", at = @At("HEAD"), cancellable = true)
    private void changeBasaltSound(BlockState state, CallbackInfoReturnable<SoundType> cir) {
        if (state.is(Blocks.BASALT)) {
            cir.setReturnValue(SoundType.STONE);
        } else if (state.is(Blocks.SMOOTH_BASALT)) {
            cir.setReturnValue(SoundType.NETHERRACK);
        }
    }
}
