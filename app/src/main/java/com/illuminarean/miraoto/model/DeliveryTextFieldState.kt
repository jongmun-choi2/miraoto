package com.illuminarean.miraoto.model

import com.illuminarean.miraoto.customCompose.TextFieldState

data class DeliveryTextFieldState(
    val address1: TextFieldState = TextFieldState.ACTIVE,
    val address2: TextFieldState = TextFieldState.ACTIVE,
    val city: TextFieldState = TextFieldState.ACTIVE,
    val postalCode: TextFieldState = TextFieldState.ACTIVE,
    val province: TextFieldState = TextFieldState.ACTIVE,
    val receiverName: TextFieldState = TextFieldState.ACTIVE,
    val receiverPhone: TextFieldState = TextFieldState.ACTIVE
)
