package model

import com.menagerie.bakers.model.Recipe
import model.Africa.kenyanList
import model.Africa.sengaleseList
import model.Americas.SCPBP
import model.Americas.americanList
import model.Americas.brazilianList
import model.Americas.burntMiso
import model.Americas.everythingSeasoning
import model.Americas.jamaicanList
import model.Americas.mexicanList
import model.Americas.peruvianList
import model.Americas.remouladeSauce
import model.Asia.chineseList
import model.Asia.indianList
import model.Asia.japaneseList
import model.Asia.kecapManis
import model.Asia.koreanList
import model.Asia.laoList
import model.Asia.seaList
import model.Asia.sinamak
import model.Europe.frenchList
import model.Europe.georgianList
import model.Europe.greekList
import model.Europe.irishList
import model.Europe.italianList
import model.Europe.romanianList
import model.MiddleEast.palestineList

object Globe {

    fun getAllRecipes() : List<Recipe> {
        return EuropeRecipes.getAllRecipes() +
                AsiaRecipes.getAllRecipes()  +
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