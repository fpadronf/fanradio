package com.ferveloper.fanradio.service

import de.sfuhrm.radiobrowser4j.ConnectionParams
import de.sfuhrm.radiobrowser4j.EndpointDiscovery
import de.sfuhrm.radiobrowser4j.RadioBrowser
import java.io.IOException


class fanradioService {

    @Throws(IOException::class)
    private fun newRadioBrowser(params: Params): RadioBrowser {
        val endpointDiscovery = EndpointDiscovery(GITHUB_URL)
        val endpoint = endpointDiscovery.discover()

        if (!endpoint.isPresent()) {
            throw Error("Radiobrowser endpoint discovery failed")
        }

        val builder = ConnectionParams.builder()
        builder.apiUrl(endpoint.get())
        builder.timeout(params.getTimeout() * 1000)
        if (params.getProxy() != null) {
            builder.proxyUri(params.getProxy().toASCIIString())
        }
        builder.userAgent(GITHUB_URL)
        val browser = RadioBrowser(builder.build())
        return browser
    }
}