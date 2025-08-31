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
    var minMeasure : DataWithUnit = DataWithUnit(-1.0,null),
    var maxMeasure: DataWithUnit? = null,
    var scalar: Double = 1.0,
    var name : String = "Undefined",
    var extraInfo : String? = null,
    var instructionName: String? = null,
){
    override fun toString(): String {
        var returnVal = this.minMeasure.scale(scalar).toString()
        if (this.maxMeasure != null) {
            returnVal = returnVal + "-" + this.maxMeasure?.scale(scalar).toString()
        }
        returnVal = returnVal + " " + this.name
        if (this.extraInfo.isNotBlank()) {
            returnVal = returnVal + "(" + this.extraInfo + ")"
        }
        return returnVal
    }

    /**
     * Deep copy constructor
     */
    constructor(old: Ingredient) : this(
        minMeasure = old.minMeasure,
        maxMeasure = old.maxMeasure,
        scalar = old.scalar,
        name = old.name,
        extraInfo = old.extraInfo,
        instructionName = old.instructionName,
    )

    /**
     * Simple constructor for an ingredient with a unit
     */
    constructor(measure: DataWithUnit, name:String) : this(
        minMeasure = measure,
        name = name,
    )

    constructor(measure:Double, unit : Unit, name:String) : this(
        minMeasure = DataWithUnit(measure.first, measure.second),
        name = name,
    )

    /**
     * Simple constructor for a ranged ingredient with a unit
     */
    constructor(minMeasure: DataWithUnit, maxMeasure: DataWithUnit, name:String) : this(
        minMeasure = minMeasure,
        maxMeasure = maxMeasure,
        name = name
    )

    /**
     * Simple constructor for a unitless ingredient
     */
    constructor(count: Double, name: String) : this(
        minMeasure = DataWithUnit(count),
        name = name,
    )

    /**
     * Simple constructor for a unitless ranged ingredient
     */
    constructor(minCount: Double, maxCount: Double, name: String) : this(
        minMeasure = DataWithUnit(minCount),
        maxMeasure = DataWithUnit(maxCount),
        name = name,
    )

    /**
     * Constructor that includes a custom name for the object to be used in the steps of the recipe
     */
    constructor(measure: DataWithUnit, name: String, extraInfo: String, instructionName: String) : this(
        minMeasure = measure,
        name = name,
        extraInfo = extraInfo,
        instructionName = instructionName,
    )

    /**
     * Constructor that includes a custom name for the object to be used in the steps of the recipe
     */
    constructor(count: Double, name: String, extraInfo: String, instructionName: String) : this(
        DataWithUnit(count),
        null,
        1.0,
        name,
        extraInfo,
        instructionName,
    )

    /**
     *Constructor for an ingredient that includes a clarification on it's prep instructions or subtype
     */
    constructor(measure: DataWithUnit, name:String, extraInfo:String) : this(
        measure,
        null,
        1.0,
        name,
        extraInfo,
        null,
    )

    /**
     *Constructor for a ranged ingredient that includes a clarification on it's prep instructions or subtype
     */
    constructor(minMeasure: DataWithUnit, maxMeasure: DataWithUnit, name:String, extraInfo:String) : this(
        minMeasure,
        maxMeasure,
        1.0,
        name,
        extraInfo,
        null,
    )

    /**
     *Constructor for a unitless ingredient that includes a clarification on it's prep instructions or subtype
     */
    constructor(count: Double, name:String, extraInfo:String) : this(
        DataWithUnit(count),
        null,
        1.0,
        name,
        extraInfo,
        null,
    )

    /**
     *Constructor for a unitless ingredient that includes a clarification on it's prep instructions or subtype
     */
    constructor(minCount: Double, maxCount: Double, name:String, extraInfo:String) : this(
        DataWithUnit(minCount),
        DataWithUnit(maxCount),
        1.0,
        name,
        extraInfo,
        null,
    )

    /**
     * Simplistic constructor; generally used for headers and sides
     */
    constructor(name: String) : this(
        DataWithUnit(-1.0),
        null,
        1.0,
        name,
        "",
        null,
    )

    /**
     * Constructor for sides that includes extra info
     */
    constructor(name:String, extraInfo:String) : this(
        DataWithUnit(-1.0),
        null,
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
        if (this.minMeasure != DataWithUnit(-1.0)) {
            this.scalar = scaleFactor
        }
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
        //var returnString = this.minMeasure.scale(scalar).toString()
        var returnString = if (this.instructionName.isNullOrBlank()) {
            this.minMeasure.scale(scalar).toString()
        } else {
            return this.instructionName!!
        }
        if (this.maxMeasure != null) {
            returnString = returnString + "-" + this.maxMeasure?.scale(scalar).toString()
        }
        returnString = returnString + " " + this.name
        return returnString
    }

    fun div(other: Double) : Ingredient {
        val newObj = Ingredient(this)
        newObj.minMeasure = newObj.minMeasure / other
        return newObj
    }
}
