package com.kuronami.pingtomap.compat.jm;

import com.kuronami.pingtomap.PingToMap;

import journeymap.api.v2.client.IClientAPI;
import journeymap.api.v2.client.IClientPlugin;
import journeymap.api.v2.common.JourneyMapPlugin;

/**
 * JourneyMap 6.x plugin entry (v2 API) for Forge 1.20.1.
 * Kept separate from the v1 plugin so JourneyMap 5.10.x and 6.0.x each scan only their own annotation.
 */
@JourneyMapPlugin(apiVersion = IClientAPI.API_VERSION)
public class PingToMapJourneyMapV2Plugin implements IClientPlugin {

    public static volatile IClientAPI api;

    @Override
    public void initialize(IClientAPI jmClientApi) {
        api = jmClientApi;
        PingToMap.LOGGER.info("JourneyMap v2 API initialized for Ping to Map");
    }

    @Override
    public String getModId() {
        return PingToMap.MODID;
    }
}
