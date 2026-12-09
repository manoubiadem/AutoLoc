package tn.esprit.autoloc.web.controller;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.http.MediaType;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.GlobalExceptionHandler;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
class ValidationTest {
 @ParameterizedTest @ValueSource(booleans = {false,true})
 void refuseDonneesInvalidesAvantService(boolean update) throws Exception {
 var service = mock(IVehiculeService.class);
 var mvc = MockMvcBuilders.standaloneSetup(new VehiculeController(service)).setControllerAdvice(new GlobalExceptionHandler()).build();
 mvc.perform((update ? put("/vehicules/1") : post("/vehicules")).contentType(MediaType.APPLICATION_JSON).content("{}"))
 .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").isNotEmpty());
 verifyNoInteractions(service);
 }
}
