package com.entrolabs.aphealthjetpackcompose.navRoutes

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Diversity3
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PregnantWoman
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.Sanitizer
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.SupervisedUserCircle
import androidx.compose.material.icons.outlined.Vaccines
import androidx.compose.ui.graphics.vector.ImageVector
import com.entrolabs.aphealthjetpackcompose.R

/**
 * Created by Chakri on 16,May,2025
 * copyright © 2025 Android Developer. All rights reserved.
 */
enum class AnmNavRoutes(
    @StringRes val title: Int,
    val icon: ImageVector,
    val route: String
) {
    HOME(
        R.string.home,
        Icons.Outlined.Home,
        "home"
    ),
    NCD_CD(
        R.string.ncd_cd,
        Icons.Outlined.Groups,
        "Ncd-Cd"
    ),
    ABHA_GENERATION(
        R.string.abha_generation,
        Icons.Outlined.Diversity3,
        "Abha Generation"
    ),
    NOTICES(
        R.string.notices,
        Icons.Outlined.Receipt,
        "Notices"
    ),
    NLEP_AP(
        R.string.nlep_ap,
        Icons.Outlined.Spa,
        "NLEP AP"
    ),
    RCH(
        R.string.rch,
        Icons.Outlined.PregnantWoman,
        "RCH"
    ),
    SANITATION(
        R.string.sanitation,
        Icons.Outlined.Sanitizer,
        "Sanitation"
    ),
    HBA_1C_SAMPLE_COLLECTION(
        R.string.hba_1c_sample_collection,
        Icons.Outlined.Vaccines,
        "HBA 1C Sample Collection"
    ),
    DR_NTR_VAIDYA_SEVA(
        R.string.dr_ntr_vaidya_seva,
        Icons.Outlined.HealthAndSafety,
        "Dr NTR Vaidya Seva"
    ),
    VHC_PROFILE(
        R.string.vhc_profile,
        Icons.Outlined.SupervisedUserCircle,
        "VHC Profile"
    ),

    PROFILE(
        R.string.profile,
        Icons.Outlined.Person,
        "profile"
    ),

    SEARCH_WITH_CITIZEN_ID(
        R.string.profile,
        Icons.Outlined.Person,
        "Search With Citizen Id"
    ),
    SURVEY_COMPLETED_DETAILS(
        R.string.profile,
        Icons.Outlined.Person,
        "Survey Completed Details"
    ),
    NCD_CD_SURVEY(
        R.string.profile,
        Icons.Outlined.Person,
        "NCD-CD Survey"
    ),

    //region Rbsk started
    AWC_STUDENT_DETAILS(
        R.string.profile,
        Icons.Outlined.Person,
        "AWC Student Details"

    ),
    AWC_STUDENT_Form(
        R.string.profile,
        Icons.Outlined.Person,
        "AWC Student Form"

    ),
    AWC_SCREENING(
        R.string.awc_screening,
        Icons.Outlined.SupervisedUserCircle,
        "AWC Screening"
    ),
    SCHOOL_SCREENING(
        R.string.school_screening,
        Icons.Outlined.SupervisedUserCircle,
        "School Screening"
    ),

    //endregion Rbsk ended

//region RCH started

    PREGNANT_WOMAN(
        R.string.profile,
        Icons.Outlined.Person,
        "Pregnant Woman"
    ),
    LACTATING_WOMAN(
        R.string.profile,
        Icons.Outlined.Person,
        "Lactating Woman"
    ),
    PW_CHILDREN_MISSED_TRACKING(
        R.string.profile,
        Icons.Outlined.Person,
        "PW Children Missed Tracking"
    ),
    HIGH_RISK_PREGNANT_WOMAN(
        R.string.profile,
        Icons.Outlined.Person,
        "High risk Pregnant Woman"
    ),
    PROMOTION_VIDEO(
        R.string.profile,
        Icons.Outlined.Person,
        "Promotion Video"
    ),
    FCM_FOLLOW_UP_TEST(
        R.string.profile,
        Icons.Outlined.Person,
        "Fcm Follow Up Test"
    ),
    ADOLOSCENT_FDP(
        R.string.profile,
        Icons.Outlined.Person,
        "Adolescent FDP"
    ),
    ADULT_FEMALE_SCREENING(
        R.string.profile,
        Icons.Outlined.Person,
        "Adult Female Screening"
    ),
    GROWTH_MONITORING(
        R.string.profile,
        Icons.Outlined.Person,
        "Growth Monitoring"
    ),
    HBYC(
        R.string.profile,
        Icons.Outlined.Person,
        "HBYC"
    ),
    HBYC_LIST(
        R.string.profile,
        Icons.Outlined.Person,
        "HBYC List"
    ),
    HBYC_DETAILS(
        R.string.profile,
        Icons.Outlined.Person,
        "HBYC Details"
    ),
    CHILD_DEATH(
        R.string.profile,
        Icons.Outlined.Person,
        "Child Death"
    )
//endregion RCH ended
}