package com.entrolabs.aphealthjetpackcompose.anm.rbsk

import androidx.compose.ui.graphics.Color
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import java.sql.Date

data class RbskList(
    val secretraitname: String,
    val SecCode: Int,
    val AnganawadiName: String,
    val AnganawadiCode: Int,
    val gradient: List<Color>,
    val navRoot: AnmNavRoutes,
    val isBubbleCard: Boolean = false,
    var isBottomSheet: Boolean = false,
    val Name:String,
    val BeneficiaryCode: Int,
    val DateOfBirth: Date,
    val Age: Int,
    val Gender: Int,
    val MobileNumber: Long,
    var innerList: List<RbskList>? = emptyList()

)

val rbsk3rdlevelofitems = listOf(
    RbskList(
        "",
        0,
        "",
        0,
        gradient6_1,
        AnmNavRoutes.AWC_SCREENING,
        isBubbleCard = false,
        isBottomSheet = true,
        "Rajasekhar",
        BeneficiaryCode = 123456789,
        DateOfBirth = Date(1996-1-20),
        Age = 28,
        Gender = 0,
        MobileNumber = 9875346894,
        innerList = null
    ),
    RbskList(
        "",
        0,
        "",
        0,
        gradient6_1,
        AnmNavRoutes.AWC_SCREENING,
        isBubbleCard = false,
        isBottomSheet = true,
        "htthtr",
        BeneficiaryCode = 12345678,
        DateOfBirth = Date(0),
        Age = 0,
        Gender = 0,
        MobileNumber = 0,
        innerList = null
    )
)

val rbsk2ndlevelofitems: List<RbskList>
    get() = listOf(
        RbskList(
            "Secretariat Name",
            105,
            "Kasarapalem",
            108,
            gradient6_1,
            AnmNavRoutes.AWC_SCREENING,
            isBubbleCard = false,
            isBottomSheet = true,
            "",
            BeneficiaryCode = 0,
            DateOfBirth = Date(0),
            Age = 0,
            Gender = 0,
            MobileNumber = 0,
            innerList = rbsk3rdlevelofitems
        ),
        RbskList(
            "Madduru Name",
            106,
            "MADDURU-1",
            110,
            gradient6_1,
            AnmNavRoutes.AWC_SCREENING,
            isBubbleCard = false,
            isBottomSheet = true,
            "",
            BeneficiaryCode = 0,
            DateOfBirth = Date(0),
            Age = 0,
            Gender = 0,
            MobileNumber = 0,
            innerList = rbsk3rdlevelofitems
        )
    )