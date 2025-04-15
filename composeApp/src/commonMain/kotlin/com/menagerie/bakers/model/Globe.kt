package com.menagerie.bakers.model

import com.menagerie.bakers.model.africa.kenyanList
import com.menagerie.bakers.model.africa.sengaleseList
import com.menagerie.bakers.model.americas.SCPBP
import com.menagerie.bakers.model.americas.americanList
import com.menagerie.bakers.model.americas.brazilianList
//import com.menagerie.bakers.model.americas.burntMiso
import com.menagerie.bakers.model.americas.everythingSeasoning
import com.menagerie.bakers.model.americas.jamaicanList
import com.menagerie.bakers.model.americas.mexicanList
import com.menagerie.bakers.model.americas.peruvianList
//import com.menagerie.bakers.model.americas.remouladeSauce
import com.menagerie.bakers.model.asia.chineseList
import com.menagerie.bakers.model.asia.indianList
import com.menagerie.bakers.model.asia.japaneseList
//import com.menagerie.bakers.model.asia.kecapManis
import com.menagerie.bakers.model.asia.koreanList
import com.menagerie.bakers.model.asia.laoList
import com.menagerie.bakers.model.asia.seaList
//import com.menagerie.bakers.model.asia.sinamak
import com.menagerie.bakers.model.europe.frenchList
import com.menagerie.bakers.model.europe.georgianList
import com.menagerie.bakers.model.europe.greekList
import com.menagerie.bakers.model.europe.hungarianList
import com.menagerie.bakers.model.europe.irishList
import com.menagerie.bakers.model.europe.italianList
import com.menagerie.bakers.model.europe.romanianList
import com.menagerie.bakers.model.middleEast.palestineList

object Globe {

    fun getAllRecipes() : List<Recipe> {
        //return EuropeRecipes.getAllRecipes() +
        //        AsiaRecipes.getAllRecipes() +
        //        NorthAmericaRecipes.getAllRecipes() +
        //        SouthAmericaRecipes.getAllRecipes() +
        //        MiddleEastRecipes.getAllRecipes() +
                return AfricaRecipes.getAllRecipes()
    }
}

//private object EuropeRecipes {
//
//    private val frenchRecipes = frenchList
//    private val irishRecipes = irishList
//    private val italianRecipes = italianList
//    private val greekRecipes = greekList
//    private val georgianRecipes = georgianList
//    private val romanianRecipes = romanianList
//    private val hungarianRecipes = hungarianList
//
//    fun getAllRecipes() : List<Recipe> {
//        return italianRecipes +
//                greekRecipes +
//                irishRecipes +
//                frenchRecipes +
//                georgianRecipes +
//                romanianRecipes +
//                hungarianRecipes
//    }
//}
//
//private object AsiaRecipes {
//    private val chineseRecipes = chineseList
//    private val indianRecipes = indianList
//    private val japaneseRecipes = japaneseList
//    private val koreanRecipes = koreanList
//    private val seaRecipes = seaList
//    private val kecapRecipe = kecapManis
//    private val sinamakRecipe = sinamak
//    private val laoRecipes = laoList
//
//    fun getAllRecipes() : List<Recipe>
//    {
//        return chineseRecipes +
//                indianRecipes +
//                japaneseRecipes +
//                koreanRecipes +
//                seaRecipes +
//                kecapRecipe +
//                sinamakRecipe +
//                laoRecipes
//    }
//}
//
//private object NorthAmericaRecipes {
//    private val americanRecipes = americanList
//    private val mexicanRecipes = mexicanList
//    private val jamaicanRecipes = jamaicanList
//
//      private val SCPBPRecipes = SCPBP
//    private val everythingRecipe = everythingSeasoning
//    private val remouladeRecipe = remouladeSauce
//    private val burntMisoRecipe = burntMiso
//
//    fun getAllRecipes() : List<Recipe> {
//        return americanRecipes +
//                mexicanRecipes +
//                SCPBPRecipes +
//                everythingRecipe +
//                remouladeRecipe +
//                jamaicanRecipes +
//                burntMisoRecipe
//    }
//}
//
//private object SouthAmericaRecipes {
//
//    private val brazilianRecipes = brazilianList
//    private val peruvianRecipes = peruvianList
//
//    fun getAllRecipes() : List<Recipe>
//    {
//        return brazilianRecipes +
//                peruvianRecipes
//    }
//}
//
//private object MiddleEastRecipes {
//
//    private val palestineRecipes = palestineList
//
//    fun getAllRecipes() : List<Recipe>
//    {
//        return palestineRecipes
//    }
//
//}

private object AfricaRecipes {

    //private val senegalRecipes = sengaleseList
    private val kenyanRecipes = kenyanList


    fun getAllRecipes() : List<Recipe>
    {
        //return senegalRecipes +
                return kenyanRecipes
    }
}