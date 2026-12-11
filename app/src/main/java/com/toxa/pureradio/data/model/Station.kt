package com.toxa.pureradio.data.model

import com.google.gson.annotations.SerializedName

data class Station(
    @SerializedName("stationuuid") val stationUuid: String,
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String,
    @SerializedName("favicon") val favicon: String,
    @SerializedName("tags") val tags: String,
    @SerializedName("country") val country: String,
    @SerializedName("countrycode") val countryCode: String? = null,
    @SerializedName("language") val language: String,
    @SerializedName("votes") val votes: Int,
    @SerializedName("codec") val codec: String? = "",
    @SerializedName("bitrate") val bitrate: Int,
    // Used to recognise other streams of the same station (see MainViewModel.findBetterStream).
    // Nullable with a default: stations saved before this field existed have no value.
    @SerializedName("homepage") val homepage: String? = null,
    // Radio Browser's pre-resolved stream URL. Many entries' `url` is a .pls/.m3u playlist
    // or a redirector that ExoPlayer can't play directly; `url_resolved` is the actual
    // stream. Nullable with a default so old saved favourites/recents still deserialize.
    @SerializedName("url_resolved") val urlResolved: String? = null
)
