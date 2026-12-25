package com.sd.exchangerates.presentation.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sd.exchangerates.R
import com.sd.exchangerates.presentation.ui.components.AddCurrencyMenu
import com.sd.exchangerates.presentation.ui.components.AmountInputTransformation
import com.sd.exchangerates.presentation.ui.components.AmountOutputTransformation
import com.sd.exchangerates.presentation.ui.contract.RateEvent
import com.sd.exchangerates.presentation.ui.contract.RateState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputDataScreen(
    state: RateState,
    onEvent: (RateEvent) -> Unit,
    stateAmount: TextFieldState,
) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    TopAppBar(
        title = {
            Text(text = stringResource(R.string.input_sum), fontSize = 24.sp)
        },
        subtitle = {
            Text(text = stringResource(R.string.rate_on_date_short, state.date))
        },
        actions = {
            if (!state.loading) {
                IconButton(
                    onClick = {
                        onEvent(RateEvent.OnClickRefresh)
                    },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Yellow,
                        contentColor = Color.Gray,
                        disabledContentColor = Color.LightGray,
                    )
                )
                {
                    Icon(Icons.Default.Refresh, contentDescription = "refresh")
                }
            } else {
                CircularProgressIndicator(
                    modifier = Modifier.padding(end=4.dp).size(36.dp),
                    color = Color.Yellow,
                    strokeWidth = 4.dp,
                    strokeCap = StrokeCap.Round,
               //     trackColor = Color.Black,
              //      gapSize = 20.dp
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.LightGray,
            titleContentColor = Color.Black,
            subtitleContentColor = Color.Black,
        )
    )

    when {
   //     state.loading -> LoadingScreen()

        state.error -> ErrorScreen { onEvent(RateEvent.OnRetryClick) }

        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    //       .imePadding()
                    .padding(horizontal = 50.dp)
                    .padding(top = 90.dp),
            ) {

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.End,
                    text = stringResource(R.string.from),
                    color = Color.White
                )

                OutlinedTextField(
                    state = stateAmount,
                    textStyle = TextStyle.Default.copy(
                        fontSize = 28.sp,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    onKeyboardAction = {
                        onEvent(RateEvent.OnClickDoneKeyboard)
                        keyboardController?.hide()
                        focusManager.clearFocus()
                    },
                    placeholder = {
                        Text(text = stringResource(R.string.enter_sum), fontSize = 12.sp)
                    },
                    isError = state.isErrorAmount,
                    supportingText = {
                        if (state.isErrorAmount) {
                            Text(
                                modifier = Modifier.fillMaxWidth(),
                                text = stringResource(R.string.enter_right_number),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    label = {
                        Text(
                            modifier = Modifier.background(Color.Transparent),
                            text = stringResource(R.string.amount),
                            color = Color.Gray
                        )
                    },
                    leadingIcon = {
                        if (state.isErrorAmount) {
                            Icon(
                                Icons.Default.Warning,
                                "errorSumma",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        unfocusedContainerColor = Color.LightGray,
                        errorCursorColor = Color.Red,
                        focusedLabelColor = Color.Red,
                        unfocusedLabelColor = Color.Red
                    ),
                    lineLimits = TextFieldLineLimits.SingleLine,
                    outputTransformation = AmountOutputTransformation(),
                    inputTransformation = AmountInputTransformation()
                )

// BASE VALUTE
                Row {
                    OutlinedTextField(
                        value = state.textBaseValute,
                        textStyle = TextStyle.Default.copy(
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center
                        ),
                        onValueChange = { newText ->
                            onEvent(RateEvent.OnChangeTextBaseValute(newText))
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        enabled = true,
                        readOnly = false,
                        placeholder = {
                            Text(text = stringResource(R.string.choose_currency), fontSize = 12.sp)
                        },
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                        }),
                        label = {
                            Text(text = stringResource(R.string.currency), color = Color.Gray)
                        },
                        trailingIcon = {
                            IconButton(onClick = {
                                onEvent(
                                    RateEvent.OnChangeBaseValuteMenuVisibility(
                                        isVisible = true,
                                        cleanEditText = true
                                    )
                                )
                            })
                            {
                                Text(text = state.baseValute.code)
                            }
                        },
                        colors = TextFieldDefaults.colors(
                            disabledTextColor = Color.White,
                            focusedContainerColor = Color.LightGray,
                            unfocusedTextColor = Color.LightGray,
                            unfocusedContainerColor = Color.LightGray,
                            disabledTrailingIconColor = Color.Gray,
                        ),
                    )
                    AddCurrencyMenu(
                        expanded = state.isBaseValuteMenuVisible,
                        currencies = state.allBaseCurrency,
                        onDismissRequest = {
                            onEvent.invoke(
                                RateEvent.OnChangeBaseValuteMenuVisibility(false)
                            )
                        },
                        onClickCurrency = { valute ->
                            onEvent.invoke(RateEvent.OnChangeBaseValute(valute))
                        }
                    )
                }

                IconButton(
                    modifier = Modifier.padding(top = 8.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Yellow,
                        contentColor = Color.Gray
                    ),
                    onClick = {
                        onEvent(RateEvent.OnClickSwap)
                    }) {
                    Icon(
                        imageVector = Icons.Default.SwapVert,
                        contentDescription = "swap"
                    )
                }

// RESULT VALUTE
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    textAlign = TextAlign.End,
                    text = stringResource(R.string.to),
                    color = Color.White
                )
                Row {
                    OutlinedTextField(
                        value = state.textResultValute,
                        textStyle = TextStyle.Default.copy(
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center
                        ),
                        onValueChange = { newText ->
                            onEvent(RateEvent.OnChangeTextResultValute(newText))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = true,
                        readOnly = false,
                        placeholder = {
                            Text(text = stringResource(R.string.choose_currency), fontSize = 12.sp)
                        },
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(onDone = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                        }),
                        label = {
                            Text(text = stringResource(R.string.currency), color = Color.Gray)
                        },
                        trailingIcon = {
                            IconButton(onClick = {
                                onEvent(
                                    RateEvent.OnChangeResultValuteMenuVisibility(
                                        isVisible = true,
                                        cleanEditText = true
                                    )
                                )
                            })
                            {
                                Text(text = state.resultValute.code)
                            }
                        },
                        colors = TextFieldDefaults.colors(
                            disabledTextColor = Color.White,
                            focusedContainerColor = Color.LightGray,
                            unfocusedTextColor = Color.LightGray,
                            unfocusedContainerColor = Color.LightGray,
                            disabledTrailingIconColor = Color.Gray,
                        ),
                    )
                    AddCurrencyMenu(
                        expanded = state.isResultValuteMenuVisible,
                        currencies = state.allResultCurrency,
                        onDismissRequest = {
                            onEvent.invoke(
                                RateEvent.OnChangeResultValuteMenuVisibility(false)
                            )
                        },
                        onClickCurrency = { valute ->
                            onEvent.invoke(RateEvent.OnChangeResultValute(valute))
                        }
                    )
                }

                Text(
                    text = stringResource(
                        R.string.rate_text,
                        state.crossRate,
                        state.baseValute.code,
                        state.resultValute.nominal,
                        state.resultValute.name
                    ),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )

                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp)
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Yellow,
                        contentColor = Color.Gray
                    ),
                    onClick = {
                        onEvent(RateEvent.OnClickButtonChange)
                    }) {
                    Text(text = stringResource(R.string.change), fontSize = 18.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewInputDataScreen() {
    InputDataScreen(state = RateState(date = "01.01.2000"), { }, TextFieldState())
}