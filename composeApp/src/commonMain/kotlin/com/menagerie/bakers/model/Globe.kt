package com.menagerie.bakers.model

import com.menagerie.bakers.model.Africa.kenyanList
import com.menagerie.bakers.model.Africa.sengaleseList
import com.menagerie.bakers.model.Americas.SCPBP
import com.menagerie.bakers.model.Americas.americanList
import com.menagerie.bakers.model.Americas.brazilianList
import com.menagerie.bakers.model.Americas.burntMiso
import com.menagerie.bakers.model.Americas.everythingSeasoning
import com.menagerie.bakers.model.Americas.jamaicanList
import com.menagerie.bakers.model.Americas.mexicanList
import com.menagerie.bakers.model.Americas.peruvianList
import com.menagerie.bakers.model.Americas.remouladeSauce
import com.menagerie.bakers.model.Asia.chineseList
import com.menagerie.bakers.model.Asia.indianList
import com.menagerie.bakers.model.Asia.japaneseList
import com.menagerie.bakers.model.Asia.kecapManis
import com.menagerie.bakers.model.Asia.koreanList
import com.menagerie.bakers.model.Asia.laoList
import com.menagerie.bakers.model.Asia.seaList
import com.menagerie.bakers.model.Asia.sinamak
import com.menagerie.bakers.model.Europe.frenchList
import com.menagerie.bakers.model.Europe.georgianList
import com.menagerie.bakers.model.Europe.greekList
import com.menagerie.bakers.model.Europe.irishList
import com.menagerie.bakers.model.Europe.italianList
import com.menagerie.bakers.model.Europe.romanianList
import com.menagerie.bakers.model.MiddleEast.palestineList

object Globe {

    fun getAllRecipes() : List<Recipe> {
        return EuropeRecipes.getAllRecipes() +
                AsiaRecipes.getAllRecipes() +
                NorthAmericaRecipes.getAllRecipes() +
                SouthAmericaRecipes.getAllRecipes() +
                MiddleEastRecipes.getAllRecipes() +
                AfricaRecipes.getAllRecipes()
    }
}

private object EuropeRecipes {

    private val frenchRecipes = frenchList
    private val irishRecipes = irishList
    private val italianRecipes = italianList
    private val greekRecipes = greekList
    private val georgianRecipes = georgianList
    private val romanianRecipes = romanianList

    fun getAllRecipes() : List<Recipe> {
        return italianRecipes +
                greekRecipes +
                irishRecipes +
                frenchRecipes +
                georgianRecipes +
                romanianRecipes
    }
}

private object AsiaRecipes {
    private val chineseRecipes = chineseList
    private val indianRecipes = indianList
    private val japaneseRecipes = japaneseList
    private val koreanRecipes = koreanList
    private val seaRecipes = seaList
    private val kecapRecipe = kecapManis
    private val sinamakRecipe = sinamak
    private val laoRecipes = laoList

    fun getAllRecipes() : List<Recipe>
    {
        return chineseRecipes +
                indianRecipes +
                japaneseRecipes +
                koreanRecipes +
                seaRecipes +
                kecapRecipe +
                sinamakRecipe +
                laoRecipes
    }
}

private object NorthAmericaRecipes {
    private val americanRecipes = americanList
    private val mexicanRecipes = mexicanList
    private val jamaicanRecipes = jamaicanList

      private val SCPBPRecipes = SCPBP
    private val everythingRecipe = everythingSeasoning
    private val remouladeRecipe = remouladeSauce
    private val burntMisoRecipe = burntMiso

    fun getAllRecipes() : List<Recipe> {
        return americanRecipes +
                mexicanRecipes +
                SCPBPRecipes +
                everythingRecipe +
                remouladeRecipe +
                jamaicanRecipes +
                burntMisoRecipe
    }
}

private object SouthAmericaRecipes {

    private val brazilianRecipes = brazilianList
    private val peruvianRecipes = peruvianList

    fun getAllRecipes() : List<Recipe>
    {
        return brazilianRecipes +
                peruvianRecipes
    }
}

private object MiddleEastRecipes {

    private val palestineRecipes = palestineList

    fun getAllRecipes() : List<Recipe>
    {
        return palestineRecipes
    }

}

private object AfricaRecipes {

    private val senegalRecipes = sengaleseList
    private val kenyanRecipes = kenyanList


    fun getAllRecipes() : List<Recipe>
    {
        return senegalRecipes +
                kenyanRecipes
    }
}