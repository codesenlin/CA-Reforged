package com.xero.mcpews.event

import com.google.gson.annotations.SerializedName

abstract class BaseEvent : Event() {
    @field:SerializedName("AccountType")
    var accountType: Int = 0
        private set
    @field:SerializedName("ActiveSessionID")
    var activeSessionID: String? = null
        private set
    @field:SerializedName("AppSessionID")
    var appSessionID: String? = null
        private set
    @field:SerializedName("Biome")
    var biome: Int = 0
        private set
    @field:SerializedName("Build")
    var build: String? = null
        private set
    @field:SerializedName("BuildPlat")
    var buildPlatform: Int = 0
        private set
    @field:SerializedName("Cheevos")
    var isCheevos: Boolean = false
        private set
    @field:SerializedName("ClientId")
    var clientId: String? = null
        private set
    @field:SerializedName("CurrentInput")
    var currentInput: Int = 0
        private set
    @field:SerializedName("DeviceSessionId")
    var deviceSessionId: String? = null
        private set
    @field:SerializedName("Dim")
    var dimension: Int = 0
        private set
    @field:SerializedName("Direction")
    var direction: String? = null
        private set
    @field:SerializedName("Mode")
    var mode: Int = 0
        private set
    @field:SerializedName("Plat")
    var platform: String? = null
        private set
    @field:SerializedName("PlayerGameMode")
    var playerGameMode: Int = 0
        private set
    @field:SerializedName("Treatments")
    var treatments: String? = null
        private set
    @field:SerializedName("locale")
    var locale: String? = null
        private set
    @field:SerializedName("vrMode")
    var isVRMode: Boolean = false
        private set
}
