package io.github.kosmx.emotes.arch.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import io.github.kosmx.emotes.main.EmoteHolder;
import net.minecraft.client.KeyboardHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KeyboardHandler.class, priority = 1000)
public class KeyEventMixin {

    @Inject(method = "keyPress", at = @At(value = "HEAD"))
    private void onKeyPress(long window, int key, int scancode, int action, int modifiers, CallbackInfo ci) {
        // action == 1 คือการกด (Press)
        if (action == 1) {
            // ส่งสัญญาณปุ่มไปที่ Emote Mod
            EmoteHolder.handleKeyPress(InputConstants.getKey(key, scancode));

            // "สำคัญ": ไม่ใส่ ci.cancel() เพื่อให้ TaCZ (ซึ่งอยู่ที่ TAIL)
            // ได้รับสัญญาณปุ่มนี้และทำงานต่อไปได้พร้อมกัน
        }
    }
}