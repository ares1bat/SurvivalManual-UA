package org.ligi.survivalmanual.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import org.ligi.survivalmanual.R


data class NavigationEntry(val url: String,
                           @StringRes val titleRes: Int,
                           @DrawableRes val iconRes: Int? = null,
                           val isAppendix: Boolean = false,
                           val isListed: Boolean = true)

data class NavigationEntryWithId(val id: Int,
                            val entry: NavigationEntry)

val navigationEntryMap = arrayOf(
        NavigationEntry("Introduction", R.string.introduction, R.drawable.ic_info_outline),
        NavigationEntry("Medicine", R.string.basic_medicine, R.drawable.ic_healing),
        NavigationEntry("AirRaid", R.string.air_raid, R.drawable.ic_security),
        NavigationEntry("Mines", R.string.mines, R.drawable.ic_warning),
        NavigationEntry("Blackout", R.string.blackout, R.drawable.ic_power),
        NavigationEntry("Kits", R.string.kits, R.drawable.ic_business_center),
        NavigationEntry("Psychology", R.string.psychology, R.drawable.ic_psychology),
        NavigationEntry("Water", R.string.water, R.drawable.ic_local_drink),
        NavigationEntry("Cold", R.string.cold, R.drawable.ic_ac_unit),
        NavigationEntry("Shelter", R.string.shelter, R.drawable.ic_store),
        NavigationEntry("Fire", R.string.fire, R.drawable.ic_whatshot),
        NavigationEntry("DirectionFinding", R.string.directionfinding, R.drawable.ic_explore),
        NavigationEntry("Signaling", R.string.signaling, R.drawable.ic_flag),
        NavigationEntry("Credits", R.string.credits, R.drawable.ic_star)
).mapIndexed(::NavigationEntryWithId)

val titleResByURLMap = navigationEntryMap.associate { it.entry.url to it.entry.titleRes }
fun getTitleResByURL(url: String) = titleResByURLMap[url.split("#").first()]

