@Composable
fun Inicio(viewModel: MainViewModel) {

    LaunchedEffect(Unit) {
        viewModel.cargar()
    }

    Column {
        Text("Saldo")

        viewModel.lista.forEach {
            Text("${it.tipo} - ${it.monto}")
        }
    }
}