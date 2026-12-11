package com.example.calculator

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.theme.AccumulationCellBg
import com.example.ui.theme.ArefRuqaaFontFamily
import com.example.ui.theme.CairoFontFamily
import com.example.ui.theme.GoldDivider
import com.example.ui.theme.HeaderBlue
import com.example.ui.theme.HeaderGoldText
import com.example.ui.theme.InputCellBg
import com.example.ui.theme.InputTextBlue
import com.example.ui.theme.LabelCellBg
import com.example.ui.theme.LabelTextDark
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.PageBackground
import com.example.ui.theme.ResultCellBg
import com.example.ui.theme.SignatureFontFamily
import com.example.ui.theme.SignatureRed
import com.example.ui.theme.TableBorderColor
import com.example.ui.theme.TableHeaderGrayBlue

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
            .verticalScroll(scrollState)
            .navigationBarsPadding()
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        OfficialHeader()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp)
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            InputsTable(
                state = state,
                onCurrentReadingChange = viewModel::onCurrentReadingChanged,
                onPreviousReadingChange = viewModel::onPreviousReadingChanged,
                onCyclesCountChange = viewModel::onCyclesCountChanged,
                onCycleLimitChange = viewModel::onCycleLimitChanged,
            )

            ResultsTable(state = state)

            OfficialFooter()
        }
    }
}

@Composable
private fun OfficialHeader() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderBlue)
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_civilization_centers),
                        contentDescription = stringResource(id = R.string.cd_logo_civilization),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = stringResource(id = R.string.authority_title),
                        fontFamily = ArefRuqaaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        lineHeight = 28.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = stringResource(id = R.string.city_title),
                        fontFamily = ArefRuqaaFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        color = HeaderGoldText,
                        textAlign = TextAlign.Center,
                    )
                }

                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_tenth_ramadan),
                        contentDescription = stringResource(id = R.string.cd_logo_tenth_ramadan),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(NavyPrimary)
                .padding(vertical = 8.dp, horizontal = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(id = R.string.app_subtitle),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .background(GoldDivider),
        )
    }
}

@Composable
private fun InputsTable(
    state: CalculatorUiState,
    onCurrentReadingChange: (String) -> Unit,
    onPreviousReadingChange: (String) -> Unit,
    onCyclesCountChange: (String) -> Unit,
    onCycleLimitChange: (String) -> Unit,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = NavyPrimary),
    ) {
        TableSectionBanner(title = stringResource(id = R.string.section_inputs))
        TableColumnHeaderRow()

        InputTableRow(
            label = stringResource(id = R.string.input_current_reading),
            value = state.currentReadingInput,
            onValueChange = onCurrentReadingChange,
            imeAction = ImeAction.Next,
            onImeAction = { focusManager.moveFocus(FocusDirection.Down) },
            testTag = "input_current_reading",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        InputTableRow(
            label = stringResource(id = R.string.input_previous_reading),
            value = state.previousReadingInput,
            onValueChange = onPreviousReadingChange,
            imeAction = ImeAction.Next,
            onImeAction = { focusManager.moveFocus(FocusDirection.Down) },
            testTag = "input_previous_reading",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        InputTableRow(
            label = stringResource(id = R.string.input_cycles_count),
            value = state.cyclesCountInput,
            onValueChange = onCyclesCountChange,
            imeAction = ImeAction.Next,
            onImeAction = { focusManager.moveFocus(FocusDirection.Down) },
            testTag = "input_cycles_count",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        InputTableRow(
            label = stringResource(id = R.string.input_cycle_limit),
            value = state.cycleLimitInput,
            onValueChange = onCycleLimitChange,
            imeAction = ImeAction.Done,
            onImeAction = { focusManager.clearFocus() },
            testTag = "input_cycle_limit",
        )
    }
}

@Composable
private fun ResultsTable(state: CalculatorUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = NavyPrimary),
    ) {
        TableSectionBanner(title = stringResource(id = R.string.section_results))
        TableColumnHeaderRow()

        ResultTableRow(
            label = stringResource(id = R.string.result_consumed_qty),
            value = state.consumedQuantityText,
            testTag = "result_consumed_qty",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        ResultTableRow(
            label = stringResource(id = R.string.result_avg_consumption),
            value = state.averageConsumptionText,
            testTag = "result_avg_consumption",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        AccumulationResultRow(
            label = stringResource(id = R.string.result_accumulation_qty),
            value = state.accumulationQuantityText,
            testTag = "result_accumulation_qty",
        )
        HorizontalDivider(thickness = 1.dp, color = TableBorderColor)

        ResultTableRow(
            label = stringResource(id = R.string.result_adjusted_previous),
            value = state.adjustedPreviousText,
            testTag = "result_adjusted_previous",
        )
    }
}

@Composable
private fun TableSectionBanner(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(NavyPrimary)
            .padding(vertical = 7.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun TableColumnHeaderRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .background(TableHeaderGrayBlue),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
                .padding(vertical = 6.dp, horizontal = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(id = R.string.col_statement),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
        }
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(TableBorderColor),
        )
        Box(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
                .padding(vertical = 6.dp, horizontal = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(id = R.string.col_value),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun InputTableRow(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    imeAction: ImeAction,
    onImeAction: () -> Unit,
    testTag: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
                .background(LabelCellBg)
                .padding(horizontal = 10.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = LabelTextDark,
            )
        }
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(TableBorderColor),
        )
        Box(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
                .background(InputCellBg),
            contentAlignment = Alignment.Center,
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        fontFamily = CairoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = InputTextBlue,
                        textAlign = TextAlign.Center,
                    ),
                    cursorBrush = SolidColor(InputTextBlue),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = imeAction,
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { onImeAction() },
                        onDone = { onImeAction() },
                    ),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp, vertical = 14.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            innerTextField()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(testTag),
                )
            }
        }
    }
}

@Composable
private fun ResultTableRow(
    label: String,
    value: String,
    testTag: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
                .background(LabelCellBg)
                .padding(horizontal = 10.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = LabelTextDark,
            )
        }
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(TableBorderColor),
        )
        Box(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
                .background(ResultCellBg)
                .padding(horizontal = 8.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = value,
                    style = TextStyle(
                        fontFamily = CairoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = LabelTextDark,
                        textAlign = TextAlign.Center,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(testTag),
                )
            }
        }
    }
}

@Composable
private fun AccumulationResultRow(
    label: String,
    value: String,
    testTag: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(0.58f)
                .fillMaxHeight()
                .background(NavyPrimary)
                .padding(horizontal = 10.dp, vertical = 13.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
            )
        }
        Box(
            modifier = Modifier
                .weight(0.42f)
                .fillMaxHeight()
                .background(AccumulationCellBg)
                .border(width = 3.dp, color = NavyPrimary)
                .padding(horizontal = 8.dp, vertical = 13.dp),
            contentAlignment = Alignment.Center,
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = value,
                    style = TextStyle(
                        fontFamily = CairoFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = NavyPrimary,
                        textAlign = TextAlign.Center,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(testTag),
                )
            }
        }
    }
}

@Composable
private fun OfficialFooter() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier.padding(start = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(id = R.string.signature_name),
                fontFamily = SignatureFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = SignatureRed,
                textAlign = TextAlign.Center,
            )
            Canvas(
                modifier = Modifier
                    .width(155.dp)
                    .height(18.dp),
            ) {
                val w = size.width
                val h = size.height

                val upperCurve = Path().apply {
                    moveTo(w * 0.04f, h * 0.28f)
                    quadraticTo(w * 0.50f, h * 0.02f, w * 0.96f, h * 0.34f)
                }
                val lowerCurve = Path().apply {
                    moveTo(w * 0.14f, h * 0.68f)
                    quadraticTo(w * 0.54f, h * 0.44f, w * 0.88f, h * 0.74f)
                }

                drawPath(
                    path = upperCurve,
                    color = SignatureRed,
                    style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round),
                )
                drawPath(
                    path = lowerCurve,
                    color = SignatureRed,
                    style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round),
                )
            }
        }

        Image(
            painter = painterResource(id = R.drawable.logo_water_network),
            contentDescription = stringResource(id = R.string.cd_logo_water_network),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(116.dp)
                .clip(CircleShape),
        )
    }
}
