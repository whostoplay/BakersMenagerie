package view

import SortBy
import androidx.compose.runtime.Composable
import model.Globe
import model.Recipe
import recipeappkmp.shared.generated.resources.Res
import recipeappkmp.shared.generated.resources._10_strawberries
import kotlin.time.Duration

@Composable
fun getFilteredRecipeList(
    tags : List<String>,
    search : String,
    lockTag : String,
    sortBy: SortBy,
    returnAny: Boolean,
    reverse: Boolean,
    showMissing: Boolean = false,
) : List<Recipe> {
    val items = getRecipeList()

    var recipes: List<Recipe>

    recipes = if (!returnAny)
        items.filter { it.tags.keys.containsAll(tags) }
    else if (tags.isNotEmpty())
        findMatchingStrings(items, tags)
    else
        items

    recipes = recipes.filter {

        for(item in it.ingredients) {
            fuzzyPartialMatch(
                item.lowercase(),
                search.lowercase(),
                2
            )
        }

        fuzzyPartialMatch(
            it.title.lowercase(),
            search.lowercase(),
            2
        )
    }

    if (lockTag != "" && lockTag != "SURPRISE") {
        recipes = recipes.filter { it.tags.contains(lockTag) }
    }

    recipes = when (sortBy) {
        SortBy.Name -> recipes.sortedBy { recipe -> recipe.title }
        SortBy.Time -> recipes.sortedBy { recipe -> (recipe.prepTime + recipe.cookTime) }
        SortBy.Ingredients -> recipes.sortedBy { recipe -> recipe.ingredients.count() }
    }

    recipes =
        if (showMissing)
            recipes.inverseFilter {
                isMissing(it)
            }
        else
            recipes.filter {
               isMissing(it)
            }

    if (reverse)
        recipes = recipes.reversed()

    return recipes
}

@Composable
fun getRecipeList() : List<Recipe> {
    return Globe.getAllRecipes()
}

fun findMatchingStrings(list1: List<Recipe>, list2: List<String>): List<Recipe> {
    return list1.filter { str1 -> list2.any { str2 -> str1.tags.contains(str2) } }
}

fun <T> Iterable<T>.inverseFilter(predicate: (T) -> Boolean): List<T> {
    return filter { !predicate(it) }
}

fun levenshteinDistance(s1: String, s2: String): Int {
    val m = s1.length
    val n = s2.length
    val dp = Array(m + 1) { IntArray(n + 1) }

    for (i in 0..m) {
        dp[i][0] = i
    }
    for (j in 0..n) {
        dp[0][j] = j
    }

    for (i in 1..m) {
        for (j in 1..n) {
            val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
            dp[i][j] = minOf(
                dp[i - 1][j] + 1,      // Deletion
                dp[i][j - 1] + 1,      // Insertion
                dp[i - 1][j - 1] + cost // Substitution
            )
        }
    }
    return dp[m][n]
}

fun fuzzyPartialMatch(title: String, query: String, maxDistance: Int = 1): Boolean {
    val titleLower = title.lowercase()
    val queryLower = query.lowercase()

    for (i in 0..titleLower.length - queryLower.length) {
        val substring = titleLower.substring(i, i + queryLower.length)
        if (levenshteinDistance(substring, queryLower) <= maxDistance) {
            return true
        }
    }
    return false
}

fun isMissing(recipe: Recipe) : Boolean {
    return  recipe.image != Res.drawable._10_strawberries
            && recipe.cookTime != Duration.INFINITE
            && recipe.prepTime != Duration.INFINITE
            && recipe.servings != "Enough"
}