package id.antasari.p06.wargahub.ui.theme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val Light = lightColorScheme(
    primary=Color(0xFF9A3925), onPrimary=Color.White,
    primaryContainer=Color(0xFFFFDBCA), onPrimaryContainer=Color(0xFF481508),
    secondary=Color(0xFF335846), secondaryContainer=Color(0xFFD1EAD8),
    onSecondaryContainer=Color(0xFF112F20),
    background=Color(0xFFFFFAF3), surface=Color(0xFFFFFAF3),
    surfaceVariant=Color(0xFFEEE0D6), onSurface=Color(0xFF291D17),
    onSurfaceVariant=Color(0xFF584740), outline=Color(0xFF826F65),
    surfaceContainerLowest=Color.White, surfaceContainerLow=Color(0xFFFBF1E7),
    surfaceContainer=Color(0xFFF8EDE0), surfaceContainerHigh=Color(0xFFF4E7DC),
    surfaceContainerHighest=Color(0xFFEEDFD1)
)
private val Dark = darkColorScheme(
    primary=Color(0xFFFFAD8F), onPrimary=Color(0xFF531B0D),
    primaryContainer=Color(0xFF77311D), onPrimaryContainer=Color(0xFFFFDCCE),
    secondary=Color(0xFFA1D2B6), secondaryContainer=Color(0xFF214D36),
    onSecondaryContainer=Color(0xFFD1EAD8),
    background=Color(0xFF211914), surface=Color(0xFF211914),
    surfaceVariant=Color(0xFF584740), onSurface=Color(0xFFF6E6DA),
    onSurfaceVariant=Color(0xFFDFCCC0), outline=Color(0xFFAF998F),
    surfaceContainerLowest=Color(0xFF17110E), surfaceContainerLow=Color(0xFF2C211C),
    surfaceContainer=Color(0xFF352822), surfaceContainerHigh=Color(0xFF40312B),
    surfaceContainerHighest=Color(0xFF503E35)
)
private val AppType = Typography(
    headlineLarge=TextStyle(fontFamily=FontFamily.Serif, fontWeight=FontWeight.Bold, fontSize=32.sp, lineHeight=40.sp),
    titleLarge=TextStyle(fontFamily=FontFamily.Serif, fontWeight=FontWeight.Bold, fontSize=24.sp, lineHeight=32.sp),
    titleMedium=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.SemiBold, fontSize=18.sp, lineHeight=26.sp),
    bodyLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.Normal, fontSize=16.sp, lineHeight=24.sp),
    labelLarge=TextStyle(fontFamily=FontFamily.SansSerif, fontWeight=FontWeight.SemiBold, fontSize=14.sp, lineHeight=20.sp)
)
@Composable
fun WargaTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme=if (dark) Dark else Light, typography=AppType,
        shapes=Shapes(small=RoundedCornerShape(9.dp), medium=RoundedCornerShape(15.dp),
            large=RoundedCornerShape(22.dp)), content=content)
}
