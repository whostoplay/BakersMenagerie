package view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import model.TagType
import recipeappkmp.shared.generated.resources.Res


@Composable
fun BookShelf(
    onClick: (String) -> Unit,
    isLarge: Boolean,
    tags: Map<String, TagType>
) {

    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(
                available: Offset, source: NestedScrollSource
            ): Offset {
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset, available: Offset, source: NestedScrollSource
            ): Offset {
                val delta = available.y
                return super.onPostScroll(consumed, available, source)
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                return super.onPreFling(available)
            }
        }
    }

    Box(
        modifier = Modifier
    ) {
        Column(
            modifier = Modifier
                .padding(top = 10.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {

            Spacer(modifier = Modifier.weight(if(isLarge) .5f else .05f))

            Text(text = "What Do You Want To Cook Today?", textAlign = TextAlign.Center)

            Row(modifier = Modifier.weight(.3f)) {
                Button(onClick = { onClick("") }) {
                    Text("Everything!")
                }
                Button(onClick = {onClick("SURPRISE")}) {
                    Text("Anything!")
                }
            }

            for (type in tags.values.toSet().toList().sorted()) // get all unique tag types
            {
                var show by remember { mutableStateOf(isLarge) }

                Box(modifier = Modifier.weight(if(show) 1f else .125f)) {
                    Column {
                        var list =
                            tags.filterValues { it == type }.keys.toList() // get list of all keys that have this value
                        list = list.sorted()

                        if(isLarge.not()) {
                            Row {
                                Text(
                                    "Cook By ".plus(type.name).plus(if(show) "  >" else "   v"),
                                    modifier = Modifier.clickable { show = !show
                                    })

                            }
                        }
                        else {
                            Text("Cook By ".plus(type.name))
                        }

                        val listState = rememberLazyGridState()

                        if(show) {
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(if (isLarge) 4 else 2),
                                state = listState,
                                modifier = Modifier.width(if (isLarge) 600.dp else 350.dp)
                            ) {
                                items(list.size) { item ->
                                    val tag = list[item]
                                    Button(
                                        onClick = { onClick(tag) },
                                        modifier = Modifier.width(30.dp)
                                    ) {
                                        Text(tag)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(.5f))

        }
    }
}