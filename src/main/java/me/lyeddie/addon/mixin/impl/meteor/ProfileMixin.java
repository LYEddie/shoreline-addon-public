package me.lyeddie.addon.mixin.impl.meteor;

import me.lyeddie.addon.util.tabs.TabConfigs;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.profiles.Profile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.io.File;

/** Includes the addon's tab settings in profiles that save modules. */
@Mixin(value = Profile.class, remap = false)
public abstract class ProfileMixin {

    @Shadow public Setting<Boolean> modules;
    @Shadow public abstract File getFile();

    @Inject(method = "save", at = @At("TAIL"))
    private void shoreline$saveTabConfigs(CallbackInfo ci) {
        if (!modules.get()) return;

        File folder = getFile();
        TabConfigs configs = TabConfigs.get();
        if (folder != null && configs != null) configs.save(folder);
    }

    @Inject(method = "load", at = @At("HEAD"))
    private void shoreline$loadTabConfigs(CallbackInfo ci) {
        if (!modules.get()) return;

        File folder = getFile();
        TabConfigs configs = TabConfigs.get();
        if (folder == null || configs == null || configs.getFile() == null) return;
        if (!new File(folder, configs.getFile().getName()).isFile()) return;

        configs.load(folder);
        configs.save();
    }
}
