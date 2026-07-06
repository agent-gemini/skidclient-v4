package hack.echo.client;
import hack.echo.client.chunk.BlockEspManager;
import hack.echo.client.command.CommandManager;
import hack.echo.client.config.FeatureConfig;
import hack.echo.client.event.EventManager;
import hack.echo.client.vulkan.api.VulkanDevice;
import hack.echo.client.particle.ParticleManager;
import hack.echo.client.features.FeatureManager;
import hack.echo.client.friends.FriendManager;
import hack.echo.client.handlers.HandlerManager;
import hack.echo.client.render.Shaders;
import hack.echo.client.render2.api.Draw2D;
import hack.echo.client.render2.impl.opengl.font.Fonts;
import hack.echo.client.render2.impl.vulkan.api.VkDraw2D;
import hack.echo.client.render3.api.Draw3D;
import hack.echo.client.render2.impl.opengl.api.GlDraw2D;
import hack.echo.client.render3.impl.gl.api.GlDraw3D;
import hack.echo.client.vulkan.utils.VkContext;
import hack.echo.client.render3.impl.vk.api.VkDraw3D;
import hack.echo.client.chunk.ChunkManager;
import hack.echo.client.screens.ScreenManager;
import hack.echo.client.spotify.SpotifyManager;
import hack.echo.client.utils.VulkanUtil;
import hack.echo.client.utils.audio.EchoAudio;
//? if <= 26.1.2 {
import hack.echo.client.vulkan.utils.VkContext_1_21_11;
//?} else {
/*import hack.echo.client.vulkan.utils.VkContext_26_2;
 *///?}
import hack.echo.client.vulkan.memory.VkImage;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//TODO: Auth dependency on rotation utils
public class Echo implements ModInitializer {
    public static final String MOD_ID = "skidclient-v4";
    public static Echo INSTANCE;
    public static FeatureManager featureManager;
    public static FriendManager friendManager;
    public static ScreenManager screenManager;
    public static FeatureConfig featureConfig;
    public static HandlerManager handlerManager;
    public static BlockEspManager blockEspManager;
    public static CommandManager commandManager;
    // auth removed for open-source
    public static volatile boolean isDestroyed = false;
    public static Draw2D draw2D;
    public static Draw3D draw3d;
    public static VkContext vkContext;
    public static ChunkManager chunkManager;
    public static SpotifyManager spotifyManager;
    public static ParticleManager particleManager;
    public static VulkanDevice vulkanDevice;

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    // "+auth-related"
    @Override
    public void onInitialize() {
        INSTANCE = this;
        LOGGER.info("SkidClient-v4 initializing");
        // Initialization of subsystems has been simplified for the open-source release.
    }
    // auth removed for open-source

    // Resource reload handling removed for simplified open-source build.
}