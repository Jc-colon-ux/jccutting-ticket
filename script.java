let vouchers = [];

function agregarVoucher() {
  const valor = parseFloat(document.getElementById("inputVoucher").value);
  vouchers.push(valor);

  const total = vouchers.reduce((a, b) => a + b, 0);
  document.getElementById("total").innerText = total.toFixed(2);
}

function Combinar() {

    let orden = document.getElementById("inputVoucher").value;

    if (orden === "") {
        alert("Ingrese un número de orden");
        return;
    }

    // Genera número aleatorio de 6 dígitos
    let numero6 = Math.floor(100000 + Math.random() * 900000);

    // Combina orden + número aleatorio
    let voucherFinal = orden + "-" + numero6;

    // Coloca resultado en el input
    document.getElementById("inputVoucher").value = voucherFinal;

    alert("Voucher combinado: " + voucherFinal);
}

<script>
function Ordenes(){
    let voucher = document.getElementById("inputVoucher").value;

    if(voucher==""){
        alert("Ingrese un voucher");
        return;
    }

    let lista = document.getElementById("listaOrdenes");

    let nuevaOrden = document.createElement("li");
    nuevaOrden.innerText = "Voucher: " + voucher;

    lista.appendChild(nuevaOrden);
}
</script>