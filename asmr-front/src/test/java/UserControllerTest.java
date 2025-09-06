import com.fasterxml.jackson.databind.ObjectMapper;
import com.karson.front.AsmrFrontApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class) // 关键！JUnit4 要加
@SpringBootTest(classes = AsmrFrontApplication.class)
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void contextLoads() {
        System.out.println("helloworld");
    }

    @Test
    public void testGetInfo() throws Exception {
        // 假设测试用户ID为 1
        int testUid = 65;

        mvc.perform(MockMvcRequestBuilders.get("/api/album/getAlbumDetail/{albumId}", testUid)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("token","1312a438-e699-4e5a-8de2-5b270256bf60"))
                .andDo(print())
                .andExpect(status().isOk());
    }
}
