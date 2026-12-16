package id.antasari.p06.wargahub.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import id.antasari.p06.wargahub.data.ReportEntity
import id.antasari.p06.wargahub.domain.Status

@Composable
fun Brand() {
    Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(10.dp)) {
        Icon(Icons.Default.Waves, null, tint=MaterialTheme.colorScheme.primary, modifier=Modifier.size(30.dp))
        Text("WargaHub", style=MaterialTheme.typography.titleLarge)
    }
}

// Ilustrasi dekoratif kampung di tepi sungai. Tidak memerlukan data lokasi.
@Composable
fun Riverside() {
    val night = MaterialTheme.colorScheme.background.luminance() < .45f
    Canvas(Modifier.fillMaxWidth().aspectRatio(1.58f).clip(MaterialTheme.shapes.large)) {
        val sx=size.width/360f
        val sy=size.height/228f
        fun box(x:Float,y:Float,w:Float,h:Float,c:Color) {
            drawRect(c,Offset(x*sx,y*sy),Size(w*sx,h*sy))
        }
        fun poly(c:Color,vararg a:Int) {
            val path=Path().apply {
                moveTo(a[0]*sx,a[1]*sy)
                for(i in 2 until a.size step 2) lineTo(a[i]*sx,a[i+1]*sy)
                close()
            }
            drawPath(path,c)
        }
        val wood=Color(0xff502c27)
        val cream=Color(0xffffe5b8)
        val roof=Color(0xffa73d25)
        val pine=Color(0xff274a3b)
        drawRect(if(night) Color(0xff382837) else Color(0xfff6d1b1))
        drawCircle(if(night) cream else Color(0xfffff0ca), 36*sx,Offset(253*sx,64*sy))
        for(i in 0..12) {
            val x=30f*i
            drawCircle(if(night) Color(0xff224037) else Color(0xff879369),
                (32+i%3*12)*sx,Offset(x*sx,149*sy))
        }
        box(0f,150f,360f,80f,if(night) Color(0xff26494a) else Color(0xff729c94))
        fun house(x:Int,y:Int,w:Int,h:Int,wall:Color,r:Color) {
            val mid=x+w/2
            for(i in listOf(x+3,mid,x+w-6))box(i.toFloat(),y+1f,4f,164f-y,wood)
            box(x.toFloat(),y.toFloat(),w.toFloat(),h.toFloat(),wall)
            poly(r,x-9,y+2,mid,y-w/2,x+w+9,y+2)
            poly(wall,x+5,y+2,mid,y-w/2+10,x+w-5,y+2)
            box(mid-5f,y-8f,10f,5f,wood)
            box(mid-8f,y+h-26f,16f,26f,wood)
            for(d in listOf(9,w-23)){
                box(x+d.toFloat(),y+6f,14f,17f,wood)
                box(x+d+2f,y+8f,10f,13f,if(night) cream else Color(0xff95b5a2))
                box(x+d+6f,y+8f,2f,13f,wood)
            }
            box(x-4f,y+h.toFloat(),w+8f,5f,wood)
        }
        house(199,115,78,33,cream,pine)
        house(114,99,87,45,Color(0xffe68f57),wood)
        house(40,111,78,36,cream,roof)
        for(x in listOf(7,305,329)){
            box(x.toFloat(),91f,5f,66f,wood)
            drawOval(pine,Offset((x-18)*sx,(x%3*20+46)*sy),Size(42*sx,80*sy))
        }
        for(i in 0..18)box((i*91%350).toFloat(),168f+i*13%58,13f+i%4*6,1.7f,cream.copy(alpha=.55f))
        poly(wood,189,190,206,194,283,194,303,187,283,203,208,203)
        poly(roof,203,191,216,177,255,177,264,191)
        box(212f,190f,45f,4f,cream)
        for(i in 0..2){
            val x=46+21*i
            poly(wood,x,33+i*6,x+8,36+i*6,x+16,32+i*6,x+8,39+i*6)
        }
    }
}

@Composable
fun Summary(rows: List<ReportEntity>) {
    val c=MaterialTheme.colorScheme
    Surface(shape=MaterialTheme.shapes.large, color=c.primaryContainer) {
        Column(Modifier.fillMaxWidth().padding(18.dp),verticalArrangement=Arrangement.spacedBy(13.dp)) {
            Text("Total laporan: ${rows.size}", style=MaterialTheme.typography.titleMedium)
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                Status.entries.forEach { status ->
                    Column(Modifier.weight(1f)) {
                        Text(rows.count { it.status==status.name }.toString(),style=MaterialTheme.typography.titleLarge)
                        Text(status.name.lowercase().replaceFirstChar { it.uppercase() },style=MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
fun ReportCard(r:ReportEntity, open:()->Unit) {
    val c=MaterialTheme.colorScheme
    OutlinedCard(onClick=open,modifier=Modifier.fillMaxWidth().testTag("report_${r.id}"),
        colors=CardDefaults.outlinedCardColors(containerColor=c.surfaceContainerLowest)) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(7.dp)) {
            Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically,
                horizontalArrangement=Arrangement.SpaceBetween) {
                Text("ID ${r.id}",style=MaterialTheme.typography.labelLarge,color=c.primary)
                Surface(shape=MaterialTheme.shapes.small,
                    color=when(r.state()) {
                        Status.BARU -> c.primaryContainer
                        Status.DIPROSES -> c.surfaceContainerHighest
                        Status.SELESAI -> c.secondaryContainer
                    }) { Text(r.status,Modifier.padding(horizontal=10.dp,vertical=4.dp),
                    style=MaterialTheme.typography.labelMedium) }
            }
            Text(r.title,style=MaterialTheme.typography.titleMedium)
            Text("${r.category}  ·  ${r.location}")
            Text(dateText(r.createdAt),style=MaterialTheme.typography.bodySmall,color=c.onSurfaceVariant)
        }
    }
}
