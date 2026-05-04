@Composable
fun Transacciones(viewModel: MainViewModel) {

    Column {
        viewModel.lista.forEach {
            Text("${it.categoria} - ${it.monto}")
        }
    }
}