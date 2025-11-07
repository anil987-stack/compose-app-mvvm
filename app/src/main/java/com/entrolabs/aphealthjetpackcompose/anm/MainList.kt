package com.entrolabs.aphealthjetpackcompose.anm

import androidx.compose.ui.graphics.Color
import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.rch.rchMaintems
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.yellowGradient

/**
 * Created by Chakri on 11,June,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */

data class ListData(
        val itemId: Long,
        val imageRes: Int,
        val itemName: String,
        val gradient: List<Color>,
        val navRoot: AnmNavRoutes,
        val isBubbleCard: Boolean = false,
        var isBottomSheet: Boolean = false,
        var innerList:List<ListData>?
)

val rbsk1stLevelItems = listOf(
        ListData(
                101,
                R.drawable.outline_home_and_garden_24,
                itemName = "AWC Screening",
                gradient6_1,
                AnmNavRoutes.AWC_SCREENING,
                innerList = null
        ),
        ListData(
                102,
                R.drawable.outline_school_24,
                itemName = "School Screening",
                gradient3_1,
                AnmNavRoutes.SCHOOL_SCREENING,
                innerList = null
        ),
)

val mainItems = listOf(
        ListData(
                1,
                R.drawable.outline_groups_3_24,
                itemName = "NCD-CD",
                gradient6_1,
                AnmNavRoutes.NCD_CD,
                isBubbleCard = true,
                innerList = null
        ),
        ListData(
                2,
                R.drawable.outline_pregnant_woman_24,
                itemName = "RCH",
                gradient6_2,
                AnmNavRoutes.RCH,
                isBubbleCard = true,
                isBottomSheet = true,
                innerList = rchMaintems
        ),
        ListData(
                3,
                R.drawable.outline_diversity_3_24,
                itemName = "Abha Generation",
                gradient3_1,
                AnmNavRoutes.ABHA_GENERATION,
                innerList = null
        ),
        ListData(
                4,
                R.drawable.outline_sticky_note_2_24,
                itemName = "Notices",
                gradient6_1,
                AnmNavRoutes.NOTICES,
                innerList = null
        ),
        ListData(
                5,
                R.drawable.outline_spa_24,
                itemName = "NLEP AP",
                gradient3_2,
                AnmNavRoutes.NLEP_AP,
                innerList = null
        ),
        ListData(
                6,
                R.drawable.outline_sanitizer_24,
                itemName = "Sanitation",
                gradient3_1,
                AnmNavRoutes.SANITATION,
                innerList = null
        ),
        ListData(
                7,
                R.drawable.outline_vaccines_24,
                itemName = "HBA 1C Sample Collection",
                gradient6_2,
                AnmNavRoutes.HBA_1C_SAMPLE_COLLECTION,
                innerList = null
        ),
        ListData(
                8,
                R.drawable.outline_home_health_24,
                itemName = "Dr NTR Vaidya Seva",
                gradient3_2,
                AnmNavRoutes.DR_NTR_VAIDYA_SEVA,
                innerList = null
        ),
        ListData(
                9,
                R.drawable.outline_clinical_notes_24,
                itemName = "VHC Profile",
                gradient3_1,
                AnmNavRoutes.VHC_PROFILE,
                innerList = null
        ),
        ListData(
                10,
                R.drawable.outline_child_care_24,
                itemName = "RBSK",
                gradient6_1,
                AnmNavRoutes.AWC_SCREENING,
                isBubbleCard = true,
                isBottomSheet = true,
                innerList = rbsk1stLevelItems
        ),
)



