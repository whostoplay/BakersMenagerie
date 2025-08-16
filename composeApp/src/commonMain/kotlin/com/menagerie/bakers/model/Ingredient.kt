package com.menagerie.bakers.model

import com.menagerie.bakers.util.DataWithUnit
import com.menagerie.bakers.util.Unit


/**
 * Ingredient object
 *
 * @author Blizzard Finnegan
 * @since To Be Merged
 */
class Ingredient(
    var measure : DataWithUnit = DataWithUnit(0.0,null),
    var scalar: Double = 1.0,
    var name : String = "Undefined",
    var extraInfo : String = ""
    var instructionName: String? = null
){
    override fun toString(): String {
        return if (extraInfo.isNotBlank()) {
            this.measure.scale(scalar).toString() + " " + name + " (" + extraInfo + ")"
        } else {
            this.measure.scale(scalar).toString() + " " + name
        }

    }

    constructor(old: Ingredient) : this(
        old.measure,
        old.scalar,
        old.name,
        old.extraInfo,
        null,
    )

    constructor(measure: DataWithUnit, name:String) : this(
        measure,
        1.0,
        name,
        "",
        null
    )

    constructor(measure: DataWithUnit, name: String, extraInfo: String, instructionName: String) : this(
        measure,
        1.0,
        name,
        extraInfo,
        instructionName,
    )

    constructor(measure: DataWithUnit, name:String, extraInfo:String) : this(
        measure,
        1.0,
        name,
        extraInfo,
        null,
    )

    /**
     * Function for use in debugging.
     * This is unformatted. Do not use in release builds.
     * @return string of all values stored in this object.
     */
    fun debugPrint(): String{
        TODO()
    }

    /**
     * Print full information, including extra info.
     * For unformatted print, use [debugPrint]. For in-recipe step use, use [toString].
     */
    fun fullPrint(): String{
        TODO()
    }

    /**
     * Scale the ingredient's measure by a factor. This does not modify this object, instead
     * returning an updated object with corrected units.
     *
     * @param scaleFactor Factor to scale the measure by.
     * @return new measure object with the data scaled by the factor passed in
     */
    fun set_scale(scaleFactor: Double) : Ingredient{
        this.scalar = scaleFactor
        return this
    }

    /**
     * Generate a new ingredient object in the alternate measurement system.
     * Does not modify this object.
     *
     * @return new Ingredient object with converted measure information. Name and extraInfo should
     * not be modified.
     */
    fun imperialMetricConvert(): Ingredient{
        TODO()
    }

    fun instructionString(): String {
        if (this.instructionName.isNullOrBlank()) {
            return this.toString()
        } else {
            return this.instructionName!!
        }
    }
}
