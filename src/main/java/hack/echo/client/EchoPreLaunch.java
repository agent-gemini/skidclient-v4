package hack.echo.client;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Pre-launch entrypoint. Auth was removed for open-sourcing; keep this minimal.
 */
public class EchoPreLaunch implements PreLaunchEntrypoint {

    private static final Logger LOGGER = LoggerFactory.getLogger("skidclient-prelaunch");

    @Override
    public void onPreLaunch() {
        // Intentionally minimal. Any pre-launch tasks can be added here.
        LOGGER.debug("SkidClient-v4 pre-launch completed");
    }
}
