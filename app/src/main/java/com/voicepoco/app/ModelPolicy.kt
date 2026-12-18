package com.voicepoco.app

object ModelPolicy {

    fun recommended(ramMb: Int, is64Bit: Boolean): ModelCatalog.Model =
        if (is64Bit && ramMb >= 7600) ModelCatalog.big else ModelCatalog.small

    fun canRun(ramMb: Int, is64Bit: Boolean, model: ModelCatalog.Model): Boolean = when (model.key) {
        "big" -> is64Bit && ramMb >= 7000
        else -> ramMb >= 3000
    }

    fun threads(cores: Int): Int = cores.coerceIn(2, 4)
}
