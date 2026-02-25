package com.example.ms_3;



import com.example.ms_3.model.Acreditacion;
import com.example.ms_3.model.AcreditacionRequest;
import com.example.ms_3.model.PuntoVenta;
import com.example.ms_3.repository.AcreditacionRepository;
import com.example.ms_3.service.AcreditacionService;
import com.example.ms_3.service.PuntoVentaClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


//Generado por Copilot
class AcreditacionServiceTest {

	private AcreditacionRepository acreditacionRepository;
	private PuntoVentaClient puntoVentaClient;
	private AcreditacionService acreditacionService;

	@BeforeEach
	void setUp() {
		acreditacionRepository = mock(AcreditacionRepository.class);
		puntoVentaClient= mock(PuntoVentaClient.class);
		acreditacionService = new AcreditacionService(acreditacionRepository, puntoVentaClient);
	}

	@Test
	void crear_acreditacion_ok_cuando_punto_venta_existe() {
		// Arrange
		int puntoVentaId = 1;
		Float importe = 1500.0f;

		AcreditacionRequest request =
				new AcreditacionRequest(importe, puntoVentaId);

		PuntoVenta pv = new PuntoVenta(puntoVentaId, "Sucursal Centro");

		when(puntoVentaClient.obtenerPorId(puntoVentaId))
				.thenReturn(pv);

		when(acreditacionRepository.save(any()))
				.thenAnswer(invocation -> invocation.getArgument(0));

		// Act
		Acreditacion resultado = acreditacionService.crearAcreditacion(request.getImporte(), request.getPuntoVentaId());

		// Assert
		assertNotNull(resultado);
		assertEquals(importe, resultado.getImporte());
		assertEquals(puntoVentaId, resultado.getPuntoVentaId());
		assertEquals("Sucursal Centro", resultado.getNombrePuntoVenta());
		assertNotNull(resultado.getFechaRecepcion());

		verify(acreditacionRepository, times(1)).save(any(Acreditacion.class));
	}

	@Test
	void crear_acreditacion_falla_cuando_punto_venta_no_existe() {
		// Arrange
		AcreditacionRequest request =
				new AcreditacionRequest(1000.0f, 99);

		when(puntoVentaClient.obtenerPorId(99))
				.thenThrow(new RuntimeException("Punto de venta no existe"));

		// Act + Assert
		RuntimeException ex = assertThrows(
				RuntimeException.class,
				() -> acreditacionService.crearAcreditacion(request.getImporte(), request.getPuntoVentaId())
		);

		assertTrue(ex.getMessage().contains("Punto de venta"));

		verify(acreditacionRepository, never()).save(any());
	}


}

