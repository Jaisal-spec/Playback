package com.maxrave.simpmusic.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.maxrave.simpmusic.ui.theme.typo

/** Kept so existing Settings references remain intact. */
object HelpLinks {
    const val DISCORD = "https://discord.gg/Rq5tWVM9Hg"
    const val GITHUB_ISSUES = "https://github.com/maxrave-dev/SimpMusic/issues"
    const val REDDIT = "https://www.reddit.com/r/simpmusic_app/"
}

@Composable
private fun GiftFeatureItem(
    title: String,
    description: String,
) {
    Column(modifier = Modifier.padding(vertical = 5.dp)) {
        Text(
            text = title,
            style = typo().bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = description,
            style = typo().bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpFeedbackSheet(onDismiss: () -> Unit) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = Color.Transparent,
        contentColor = Color.Transparent,
        dragHandle = null,
        scrimColor = Color.Black.copy(alpha = .5f),
        contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
    ) {
        SheetSurface(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 16.dp),
            ) {
                SheetHandle()

                Text(
                    text = "A Little Gift, Just For You",
                    style = typo().titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Hey Jasna!\n\nSo, here's something I wanted to give you.",
                    style = typo().bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "INTRODUCING PLAYBACK",
                    style = typo().titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Your own personal music streaming app.\n\n" +
                        "Yes, I built this especially for you!\n\n" +
                        "The idea is simple: your favourite music, whenever you want, without unnecessary interruptions.",
                    style = typo().bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "What can you do with Playback?",
                    style = typo().titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Playback isn't just another music player. It's your own little music world, packed with features you'd normally expect from premium streaming apps.",
                    style = typo().bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(10.dp))

                GiftFeatureItem(
                    title = "Music for Every Mood",
                    description = "Listen to music from across the internet and discover songs you love.",
                )
                GiftFeatureItem(
                    title = "Download & Listen Offline",
                    description = "Download your favourite tracks and enjoy them even without an internet connection.",
                )
                GiftFeatureItem(
                    title = "Zero Ads",
                    description = "No annoying advertisements interrupting your music sessions.",
                )
                GiftFeatureItem(
                    title = "No Account Needed",
                    description = "No sign-up, no login. Just open the app and start listening.",
                )
                GiftFeatureItem(
                    title = "Completely Free",
                    description = "No subscriptions, no hidden payments. Free for a lifetime.",
                )
                GiftFeatureItem(
                    title = "8D Audio Converter",
                    description = "Transform ordinary music into an immersive 8D audio experience.",
                )
                GiftFeatureItem(
                    title = "Custom UI Colours",
                    description = "Change the app's colours and make the interface match your vibe.",
                )
                GiftFeatureItem(
                    title = "5 App Logo Styles",
                    description = "Choose your favourite look for Playback.",
                )
                GiftFeatureItem(
                    title = "Jasna Edition",
                    description = "A special personalised app logo made exclusively for you.",
                )
                GiftFeatureItem(
                    title = "Your Music, Your Way",
                    description = "Explore music, manage your favourites, create playlists and enjoy your own listening experience.",
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Basically, almost everything you'd expect from premium music streaming apps like Spotify, Apple Music or YouTube Music, packed into one little app made just for you.",
                    style = typo().bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "A Little Note From MJ",
                    style = typo().titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "This isn't just something I downloaded and wrapped as a gift. I actually built it for you.\n\n" +
                        "I put a lot of time, effort, experiments and a few sleepless nights into making this happen.\n\n" +
                        "Sometimes things worked, sometimes they didn't, and sometimes I probably questioned my own decisions.\n\n" +
                        "But I hope you like it and enjoy using it as much as I enjoyed building it.\n\n" +
                        "And thank you for supporting me, guiding me and putting up with all my stupid little ideas and projects.\n\n" +
                        "Keep being yourself. Keep exploring, keep travelling, keep laughing and never stop doing the things that make you happy.",
                    style = typo().bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "ONE LIFE. LIVE IT YOUR WAY.",
                    style = typo().bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "With love,\nMJ",
                    style = typo().bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.primary,
                )

                EndOfModalBottomSheet()
            }
        }
    }
}
