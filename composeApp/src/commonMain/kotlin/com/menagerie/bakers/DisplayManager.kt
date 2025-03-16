package com.menagerie.bakers

enum class Size {
    Small,
    Medium,
    Large,
}

enum class Orientation {
    Portrait,
    Landscape,
}

enum class Device {
    Android,
    Desktop,
    Web,
}

object DisplayManager {
    var size = Size.Small
    var orientation = Orientation.Portrait
    var device = Device.Android

}