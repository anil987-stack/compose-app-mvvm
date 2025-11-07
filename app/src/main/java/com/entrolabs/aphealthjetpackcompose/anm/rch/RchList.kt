package com.entrolabs.aphealthjetpackcompose.anm.rch

import com.entrolabs.aphealthjetpackcompose.R
import com.entrolabs.aphealthjetpackcompose.anm.ListData
import com.entrolabs.aphealthjetpackcompose.navRoutes.AnmNavRoutes
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient3_2
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_1
import com.entrolabs.aphealthjetpackcompose.ui.theme.gradient6_2


val hbScreeningItems = listOf(
    ListData(
        1,
        R.drawable.outline_pregnant_woman_24,
        itemName = "Pregnant Woman",
        gradient6_1,
        AnmNavRoutes.PREGNANT_WOMAN,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.ic_child_care,
        itemName = "Lactating Woman",
        gradient3_1,
        AnmNavRoutes.LACTATING_WOMAN,
        innerList = null
    ),
)
val missedChildTrackingIem = listOf(
    ListData(
        1,
        R.drawable.pw_high_risk,
        itemName = "PW Missed Tracking",
        gradient6_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.child_growth_monitor_ic,
        itemName = "Children Missed Tracking",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
)
val eJsyIem = listOf(
    ListData(
        1,
        R.drawable.pw_ejsy,
        itemName = "Account Details Missing",
        gradient6_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.pw_ejsy,
        itemName = "Payment Failed",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
)
val highRiskPwIem = listOf(
    ListData(
        1,
        R.drawable.pw_high_risk,
        itemName = "High Risk PW Birth Planning",
        gradient6_1,
        AnmNavRoutes.HIGH_RISK_PREGNANT_WOMAN,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.pw_high_risk_transport,
        itemName = "HighRisk PW Transportation",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
)
val PregnantWomanWithoutRCHIDIem = listOf(
    ListData(
        1,
        R.drawable.pw_rch_id,
        itemName = "Pregnant Woman With out RCH ID",
        gradient6_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.pw_rch_id,
        itemName = "Pregnant Woman With Mismatched RCH ID",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
)
val anaemicPregWomanIem = listOf(
    ListData(
        1,
        R.drawable.pw_rch_id,
        itemName = "Iron-Sucrose",
        gradient6_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.blood_trans_ic,
        itemName = "Blood Transfusion",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
    ListData(
        3,
        R.drawable.pw_rch_id,
        itemName = "Both",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),
)
val adolescentFdpItem = listOf(
    ListData(
        1,
        R.drawable.school_ic,
        itemName = "School Education Department",
        gradient6_1,
        AnmNavRoutes.ADOLOSCENT_FDP,
        innerList = null
    ),
    ListData(
        2,
        R.drawable.children_female,
        itemName = "Out Of School Children",
        gradient3_1,
        AnmNavRoutes.PW_CHILDREN_MISSED_TRACKING,
        innerList = null
    ),

)

val rchMaintems = listOf(
    ListData(
        1,
        R.drawable.outline_pregnant_woman_24,
        itemName = "HB Screening(ANC-PNC)",
        gradient6_1,
        AnmNavRoutes.ABHA_GENERATION,
        isBottomSheet = true,
        innerList = hbScreeningItems
    ),
    ListData(
        2,
        R.drawable.pwandchildrenmissed,
        itemName = "PW & Children Missed Tracking",
        gradient3_1,
        AnmNavRoutes.ABHA_GENERATION,
        isBottomSheet = true,
        innerList = missedChildTrackingIem
    ),
    ListData(
        3,
        R.drawable.pw_ejsy,
        itemName = "e-JSY Payments",
        gradient6_2,
        AnmNavRoutes.NOTICES,
        isBottomSheet = true,
        innerList = eJsyIem
    ),
    ListData(
        4,
        R.drawable.pw_high_risk,
        itemName = "High Risk Pregnant Woman",
        gradient3_2,
        AnmNavRoutes.NLEP_AP,
        isBottomSheet = true,
        innerList = highRiskPwIem
    ),
    ListData(
        5,
        R.drawable.pw_eligible_couple,
        itemName = "Alert from E-asha(Eligible couple)",
        gradient6_1,
        AnmNavRoutes.RCH,
        innerList = null
    ),
    ListData(
        6,
        R.drawable.ic_videocam,
        itemName = "Promotion of normal deliveries and reduction of c-section deliveries",
        gradient3_1,
        AnmNavRoutes.PROMOTION_VIDEO,
        innerList = null
    ),
    ListData(
        7,
        R.drawable.pw_rch_id,
        itemName = "Pregnant Woman Without RCHID(as per WCD)",
        gradient6_2,
        AnmNavRoutes.HBA_1C_SAMPLE_COLLECTION,
        isBottomSheet = true,
        innerList = PregnantWomanWithoutRCHIDIem
    ),
    ListData(
        8,
        R.drawable.pw_high_risk,
        itemName = "FCM Follow Up Test",
        gradient3_2,
        AnmNavRoutes.FCM_FOLLOW_UP_TEST,
        innerList = null
    ),
    ListData(
        9,
        R.drawable.pw_doctor_ref,
        itemName = "Anaemic pregnant woman referred by family doctor",
        gradient6_1,
        AnmNavRoutes.AWC_SCREENING,
        isBottomSheet = true,
        innerList = anaemicPregWomanIem
    ),
    ListData(
        10,
        R.drawable.adolscent_fdp,
        itemName = "Adolescent FDP follow up",
        gradient3_1,
        AnmNavRoutes.VHC_PROFILE,
        isBottomSheet = true,
        innerList = adolescentFdpItem
    ),
    ListData(
        10,
        R.drawable.child_growth_monitor_ic,
        itemName = "Growth Monitoring ( 0 to 5 Years)",
        gradient3_1,
        AnmNavRoutes.GROWTH_MONITORING,
        innerList = null
    ),
    ListData(
        10,
        R.drawable.child1to5,
        itemName = "HBYC",
        gradient3_1,
        AnmNavRoutes.HBYC,
        innerList = null
    ),
    ListData(
        10,
        R.drawable.child_deaths_ic,
        itemName = "Child Deaths Status ( 0 to 5 Years)",
        gradient3_1,
        AnmNavRoutes.CHILD_DEATH,
        innerList = null
    ),
)



