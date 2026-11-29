package my.naqibrafiqi.pustaka.ui.theme.shape.extend

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import my.naqibrafiqi.pustaka.ui.theme.shape.custom.TicketShape

val PustakaExtendedShape = ExtendedShape(
    pill = RoundedCornerShape(50),
    ticket = TicketShape(
        cornerRadius = 24.dp,
        notchRadius = 14.dp
    )
)
