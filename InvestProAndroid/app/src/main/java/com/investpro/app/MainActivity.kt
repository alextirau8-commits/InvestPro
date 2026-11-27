package com.investpro.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private val Bg = Color(0xFF0B1220)
private val Panel = Color(0xFF131F32)
private val Panel2 = Color(0xFF1A2940)
private val Green = Color(0xFF39D98A)
private val Muted = Color(0xFF9AAAC0)
private val White = Color(0xFFF4F7FB)
private val Red = Color(0xFFFF6B6B)

data class Asset(val symbol: String, val name: String, val price: Double, val change: Double, val note: String)
data class Lesson(val day: Int, val title: String, val detail: String)

private val assets = listOf(
    Asset("ACME", "Acme Tecnología", 125.40, 1.8, "Empresa tecnológica ficticia"),
    Asset("IBX", "Índice Ibérico Demo", 98.25, 0.6, "Índice simulado y diversificado"),
    Asset("VERD", "Verde Energía", 42.80, -1.2, "Energías renovables ficticias"),
    Asset("SALU", "Salud Global Demo", 76.10, 0.9, "Sector salud ficticio"),
    Asset("BONO", "Bono Estable Demo", 101.15, 0.2, "Activo educativo de menor volatilidad")
)

private val lessons = listOf(
    "¿Qué significa invertir?" to "Invertir es destinar dinero a un activo con la expectativa de obtener un resultado futuro. No hay rentabilidad garantizada y puedes perder parte o todo el capital.",
    "Ahorro frente a inversión" to "El ahorro prioriza disponibilidad y estabilidad. La inversión acepta incertidumbre para buscar crecimiento a largo plazo.",
    "Riesgo y rentabilidad" to "Una rentabilidad potencial mayor suele implicar más riesgo. Desconfía de promesas de ganancias seguras o rápidas.",
    "¿Qué es una acción?" to "Una acción representa una pequeña participación en una empresa. Su precio puede subir o bajar por resultados, expectativas y condiciones del mercado.",
    "¿Qué es un ETF?" to "Un ETF agrupa varios activos y cotiza en bolsa. Puede facilitar la diversificación, aunque también tiene riesgos, costes y puede perder valor.",
    "Índices bursátiles" to "Un índice mide la evolución de un conjunto de activos según unas reglas. No se puede invertir directamente en un índice, pero sí en productos que lo replican.",
    "Interés compuesto" to "Los rendimientos reinvertidos pueden generar nuevos rendimientos con el tiempo. El efecto depende de la rentabilidad, el plazo y los costes; no es una garantía.",
    "Diversificación" to "Repartir el dinero entre distintos activos reduce la dependencia de uno solo, pero no elimina el riesgo de mercado.",
    "Inflación" to "La inflación reduce el poder adquisitivo del dinero. Compara siempre la rentabilidad con la subida de precios y los costes.",
    "Comisiones" to "Las comisiones de compra, gestión, custodia y cambio de divisa reducen el resultado. Lee los costes antes de invertir.",
    "Cómo leer un gráfico" to "Un gráfico muestra precios en el tiempo. Observa el periodo, la escala y el volumen; un gráfico por sí solo no predice el futuro.",
    "Velas japonesas" to "Cada vela resume apertura, cierre, máximo y mínimo de un periodo. Es una forma de visualizar movimientos, no una señal infalible.",
    "Tendencias" to "Una tendencia describe la dirección predominante de los precios. Puede cambiar y las tendencias pasadas no garantizan resultados futuros.",
    "Volatilidad" to "La volatilidad mide cuánto fluctúa un precio. Una alta volatilidad implica movimientos más amplios, tanto al alza como a la baja.",
    "Liquidez" to "La liquidez indica lo fácil que es comprar o vender sin mover demasiado el precio. Los activos poco líquidos pueden ser difíciles de vender.",
    "Órdenes de mercado y límite" to "Una orden de mercado busca ejecutar al mejor precio disponible. Una orden limitada fija el precio máximo de compra o mínimo de venta, pero puede no ejecutarse.",
    "Plan de inversión" to "Un plan define objetivos, plazo, aportaciones y nivel de riesgo asumible. Debe ser comprensible y revisarse cuando cambien tus circunstancias.",
    "Horizonte temporal" to "El plazo importa: el dinero que necesitarás pronto normalmente no debería exponerse a grandes fluctuaciones.",
    "Perfil de riesgo" to "Tu perfil depende de objetivos, plazo, conocimientos y capacidad emocional y económica para soportar pérdidas.",
    "Sesgos emocionales" to "El miedo y la euforia pueden llevar a comprar caro o vender en pánico. Es útil tener reglas previas y evitar decisiones impulsivas.",
    "Análisis de empresas" to "Investiga qué vende una empresa, cómo gana dinero, sus competidores, deuda, ingresos y riesgos antes de sacar conclusiones.",
    "Ingresos y beneficios" to "Los ingresos son ventas; el beneficio descuenta gastos. Mira su evolución y calidad, no solo una cifra aislada.",
    "Deuda y balance" to "La deuda puede financiar crecimiento, pero también aumentar el riesgo. Comprueba vencimientos, intereses y capacidad de pago.",
    "Dividendos" to "Algunas empresas reparten parte de sus beneficios. Un dividendo no está garantizado y el precio puede ajustarse al pagarlo.",
    "Criptoactivos" to "Los criptoactivos pueden ser extremadamente volátiles y presentar riesgos tecnológicos, regulatorios y de custodia. No son adecuados para todo el mundo.",
    "Fraudes y señales de alerta" to "Desconfía de rentabilidades garantizadas, presión para ingresar rápido, captación por mensajes privados y plataformas sin regulación verificable.",
    "Construye una cartera demo" to "Combina activos ficticios con diferentes comportamientos. Define por qué eliges cada uno y evita concentrarlo todo en una sola posición.",
    "Evalúa tus resultados" to "Compara el resultado con el riesgo asumido y el objetivo. Un acierto aislado no demuestra que una estrategia funcione.",
    "Tu estrategia personal" to "Escribe un plan sencillo: objetivo, plazo, diversificación, límites de riesgo y cuándo revisar. No inviertas dinero que necesites para gastos esenciales.",
    "Examen y próximos pasos" to "Repasa los conceptos y explica con tus palabras qué riesgos tiene cada activo. Continúa aprendiendo antes de plantearte cualquier inversión real."
).mapIndexed { i, p -> Lesson(i + 1, p.first, p.second) }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("investpro", MODE_PRIVATE)
        setContent {
            var cash by remember { mutableDoubleStateOf(prefs.getFloat("cash", 1000f).toDouble()) }
            var holdings by remember { mutableStateOf(assets.associate { it.symbol to prefs.getFloat("h_${it.symbol}", 0f).toDouble() }) }
            var completed by remember { mutableStateOf((1..30).filter { prefs.getBoolean("day_$it", false) }.toSet()) }
            var tab by remember { mutableStateOf(0) }
            var selectedLesson by remember { mutableStateOf<Lesson?>(null) }
            var tradeAsset by remember { mutableStateOf<Asset?>(null) }
            var tradeBuy by remember { mutableStateOf(true) }
            var tradeAmount by remember { mutableStateOf("100") }
            var message by remember { mutableStateOf<String?>(null) }

            val portfolioValue = assets.sumOf { (holdings[it.symbol] ?: 0.0) * it.price }
            val total = cash + portfolioValue
            MaterialTheme(colorScheme = darkColorScheme(
                background = Bg, surface = Panel, primary = Green, onPrimary = Bg,
                onBackground = White, onSurface = White, secondary = Muted
            )) {
                Surface(Modifier.fillMaxSize(), color = Bg) {
                    Column {
                        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(38.dp).background(Green, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.ShowChart, null, tint = Bg)
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(Modifier.weight(1f)) {
                                Text("INVEST PRO", fontWeight = FontWeight.Black, fontSize = 19.sp, letterSpacing = 1.sp)
                                Text("APRENDE · PRACTICA · MEJORA", color = Muted, fontSize = 9.sp, letterSpacing = 1.sp)
                            }
                            Surface(color = Color(0xFF183B32), shape = CircleShape) {
                                Text("MODO DEMO", color = Green, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
                        }
                        Box(Modifier.weight(1f)) {
                            when (tab) {
                                0 -> HomeScreen(total, cash, portfolioValue, completed.size, message)
                                1 -> MarketScreen(assets, holdings) { asset, buy -> tradeAsset = asset; tradeBuy = buy; tradeAmount = if (buy) "100" else "1" }
                                2 -> LearnScreen(completed, selectedLesson, onSelect = { selectedLesson = it }, onComplete = { day ->
                                    completed = completed + day
                                    prefs.edit().putBoolean("day_$day", true).apply()
                                    selectedLesson = null
                                })
                                else -> PortfolioScreen(cash, portfolioValue, total, assets, holdings)
                            }
                        }
                        NavigationBar(containerColor = Panel, contentColor = Muted) {
                            val items = listOf("Inicio", "Mercado", "Aprender", "Cartera")
                            val icons = listOf(Icons.Default.Home, Icons.Default.TrendingUp, Icons.Default.School, Icons.Default.AccountBalanceWallet)
                            items.forEachIndexed { index, label ->
                                NavigationBarItem(selected = tab == index, onClick = { tab = index }, icon = { Icon(icons[index], null) }, label = { Text(label, fontSize = 10.sp) }, colors = NavigationBarItemDefaults.colors(selectedIconColor = Green, selectedTextColor = Green, indicatorColor = Color(0xFF203A39), unselectedIconColor = Muted, unselectedTextColor = Muted))
                            }
                        }
                    }
                }
            }

            if (tradeAsset != null) {
                AlertDialog(
                    onDismissRequest = { tradeAsset = null },
                    containerColor = Panel,
                    title = { Text("${if (tradeBuy) "Comprar" else "Vender"} ${tradeAsset!!.symbol}") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("${tradeAsset!!.name} · ${money(tradeAsset!!.price)} por unidad", color = Muted)
                            OutlinedTextField(value = tradeAmount, onValueChange = { tradeAmount = it }, label = { Text(if (tradeBuy) "Importe en euros" else "Unidades") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                            Text("Operación simulada con precios de ejemplo. No es una cotización real.", color = Muted, fontSize = 11.sp)
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            val a = tradeAsset!!
                            val amount = tradeAmount.replace(",", ".").toDoubleOrNull()
                            if (amount == null || amount <= 0) message = "Introduce una cantidad válida."
                            else if (tradeBuy) {
                                val units = amount / a.price
                                if (amount > cash) message = "No tienes suficiente saldo virtual."
                                else {
                                    cash -= amount
                                    holdings = holdings + (a.symbol to ((holdings[a.symbol] ?: 0.0) + units))
                                    prefs.edit().putFloat("cash", cash.toFloat()).putFloat("h_${a.symbol}", holdings[a.symbol]!!.toFloat()).apply()
                                    message = "Compra virtual realizada: ${String.format(Locale.US, "%.4f", units)} unidades."
                                    tradeAsset = null
                                }
                            } else {
                                val owned = holdings[a.symbol] ?: 0.0
                                if (amount > owned) message = "No tienes tantas unidades."
                                else {
                                    holdings = holdings + (a.symbol to (owned - amount))
                                    cash += amount * a.price
                                    prefs.edit().putFloat("cash", cash.toFloat()).putFloat("h_${a.symbol}", holdings[a.symbol]!!.toFloat()).apply()
                                    prefs.edit().putFloat("cash", cash.toFloat()).apply()
                                    message = "Venta virtual realizada."
                                    tradeAsset = null
                                }
                            }
                        }) { Text("Confirmar", color = Green) }
                    },
                    dismissButton = { TextButton(onClick = { tradeAsset = null }) { Text("Cancelar") } }
                )
            }
            message?.let { msg ->
                AlertDialog(onDismissRequest = { message = null }, containerColor = Panel, title = { Text("INVEST PRO") }, text = { Text(msg) }, confirmButton = { TextButton(onClick = { message = null }) { Text("Aceptar", color = Green) } })
            }
        }
    }
}

@Composable
fun HomeScreen(total: Double, cash: Double, invested: Double, done: Int, message: String?) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Tu panel de control", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(5.dp))
            Text("Hola, inversor 👋", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("PATRIMONIO VIRTUAL TOTAL", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(money(total), fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("Capital inicial: 1.000,00 €", color = Muted, fontSize = 12.sp)
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Metric("Disponible", money(cash), Modifier.weight(1f))
                        Metric("Invertido", money(invested), Modifier.weight(1f))
                    }
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel2), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(17.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Flag, null, tint = Green)
                        Spacer(Modifier.width(8.dp))
                        Text("Reto de 30 días", fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text("$done de 30 lecciones completadas", color = Muted, fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(progress = { done / 30f }, modifier = Modifier.fillMaxWidth().height(8.dp), color = Green, trackColor = Bg)
                    Spacer(Modifier.height(7.dp))
                    Text("Aprende a tu ritmo: una lección al día.", color = Muted, fontSize = 11.sp)
                }
            }
        }
        item { SectionTitle("Tu primera misión") }
        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(15.dp)) {
                Icon(Icons.Default.MenuBook, null, tint = Green, modifier = Modifier.size(28.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Día 1 · ¿Qué significa invertir?", fontWeight = FontWeight.SemiBold)
                    Text("Descubre los conceptos básicos en Aprender.", color = Muted, fontSize = 11.sp)
                }
            }
        }
        item { Text("Los precios y activos son ficticios y solo sirven para practicar.", color = Muted, fontSize = 10.sp) }
    }
}

@Composable
fun MarketScreen(assets: List<Asset>, holdings: Map<String, Double>, onTrade: (Asset, Boolean) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Mercado demo", fontSize = 25.sp, fontWeight = FontWeight.Bold); Text("Activos ficticios para aprender a operar.", color = Muted, fontSize = 12.sp) }
        item { Surface(color = Color(0xFF3A2D1A), shape = RoundedCornerShape(12.dp)) { Text("⚠ No son precios reales ni recomendaciones de inversión.", color = Color(0xFFFFD18A), fontSize = 11.sp, modifier = Modifier.padding(12.dp)) } }
        items(assets) { asset ->
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.fillMaxWidth().padding(15.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).background(Panel2, CircleShape), contentAlignment = Alignment.Center) { Text(asset.symbol.take(1), color = Green, fontWeight = FontWeight.Bold) }
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) { Text(asset.name, fontWeight = FontWeight.SemiBold); Text(asset.symbol, color = Muted, fontSize = 11.sp) }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(money(asset.price), fontWeight = FontWeight.Bold)
                            Text("${if (asset.change >= 0) "+" else ""}${asset.change}%", color = if (asset.change >= 0) Green else Red, fontSize = 11.sp)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(asset.note, color = Muted, fontSize = 10.sp)
                    Text("Tus unidades: ${String.format(Locale.getDefault(), "%.4f", holdings[asset.symbol] ?: 0.0)}", color = Muted, fontSize = 11.sp)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { onTrade(asset, true) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Bg)) { Text("Comprar") }
                        OutlinedButton(onClick = { onTrade(asset, false) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.outlinedButtonColors(contentColor = White)) { Text("Vender") }
                    }
                }
            }
        }
    }
}

@Composable
fun LearnScreen(completed: Set<Int>, selected: Lesson?, onSelect: (Lesson?) -> Unit, onComplete: (Int) -> Unit) {
    if (selected != null) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            TextButton(onClick = { onSelect(null) }) { Icon(Icons.Default.ArrowBack, null); Text(" Volver al plan") }
            Text("DÍA ${selected.day} DE 30", color = Green, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(selected.title, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text(selected.detail, color = Muted, fontSize = 16.sp, lineHeight = 25.sp)
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Comprueba que lo has entendido", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("¿Por qué es importante conocer los riesgos antes de invertir?", color = Muted)
                    Text("Pista: ninguna inversión ofrece ganancias seguras.", color = Green, fontSize = 12.sp)
                }
            }
            Button(onClick = { onComplete(selected.day) }, enabled = selected.day !in completed, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Bg)) {
                Text(if (selected.day in completed) "Lección completada" else "Marcar como completada")
            }
        }
    } else {
        LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            item { Text("Academia", fontSize = 26.sp, fontWeight = FontWeight.Bold); Text("Tu programa de formación de 30 días.", color = Muted, fontSize = 12.sp) }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Panel2)) {
                    Column(Modifier.padding(15.dp)) {
                        Text("${completed.size}/30 días completados", color = Green, fontWeight = FontWeight.Bold)
                        LinearProgressIndicator(progress = { completed.size / 30f }, modifier = Modifier.fillMaxWidth().padding(top = 10.dp).height(7.dp), color = Green, trackColor = Bg)
                    }
                }
            }
            val weekNames = listOf("SEMANA 1 · FUNDAMENTOS", "SEMANA 2 · MERCADOS Y GRÁFICOS", "SEMANA 3 · ESTRATEGIA Y ANÁLISIS", "SEMANA 4 · PRÁCTICA Y EVALUACIÓN")
            (0..3).forEach { week ->
                item { Text(weekNames[week], color = Green, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(top = 10.dp)) }
                items(lessons.filter { it.day in when (week) { 0 -> 1..7; 1 -> 8..14; 2 -> 15..21; else -> 22..30 } }) { lesson ->
                    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).clickable { onSelect(lesson) }.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(34.dp).background(if (lesson.day in completed) Color(0xFF183B32) else Panel2, CircleShape), contentAlignment = Alignment.Center) {
                            if (lesson.day in completed) Icon(Icons.Default.Check, null, tint = Green) else Text("${lesson.day}", color = White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) { Text("Día ${lesson.day}", color = Muted, fontSize = 10.sp); Text(lesson.title, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) }
                        Icon(Icons.Default.ChevronRight, null, tint = Muted)
                    }
                }
            }
        }
    }
}

@Composable
fun PortfolioScreen(cash: Double, invested: Double, total: Double, assets: List<Asset>, holdings: Map<String, Double>) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("Mi cartera", fontSize = 26.sp, fontWeight = FontWeight.Bold); Text("Resumen de tus posiciones virtuales.", color = Muted, fontSize = 12.sp) }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text("VALOR TOTAL", color = Muted, fontSize = 10.sp)
                    Text(money(total), fontSize = 29.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Metric("Efectivo disponible", money(cash), Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    Metric("Valor de posiciones", money(invested), Modifier.fillMaxWidth())
                }
            }
        }
        item { SectionTitle("Tus posiciones") }
        items(assets.filter { (holdings[it.symbol] ?: 0.0) > 0.000001 }) { asset ->
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) { Text(asset.name, fontWeight = FontWeight.SemiBold); Text("${String.format(Locale.getDefault(), "%.4f", holdings[asset.symbol])} unidades", color = Muted, fontSize = 11.sp) }
                Text(money((holdings[asset.symbol] ?: 0.0) * asset.price), fontWeight = FontWeight.Bold)
            }
        }
        if (invested <= 0.000001) item { Text("Todavía no tienes posiciones. Ve a Mercado para realizar tu primera compra virtual.", color = Muted, fontSize = 13.sp) }
        item { Text("El valor de la cartera se calcula con precios de demostración estáticos.", color = Muted, fontSize = 10.sp) }
    }
}

@Composable
fun Metric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel2, RoundedCornerShape(12.dp)).padding(12.dp)) {
        Text(label, color = Muted, fontSize = 10.sp)
        Text(value, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}
@Composable fun SectionTitle(s: String) { Text(s, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
fun money(v: Double) = String.format(Locale("es", "ES"), "%,.2f €", v)
