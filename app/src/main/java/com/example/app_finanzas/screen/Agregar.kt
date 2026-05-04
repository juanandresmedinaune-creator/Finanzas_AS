@Composable
fun Agregar(viewModel: MainViewModel) {

    Button(onClick = {
        viewModel.agregar(
            Transaccion(
                tipo = "Gasto",
                monto = 5000.0,
                categoria = "Comida"
            )
        )
    }) {
        Text("Agregar prueba")
    }
}