package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.service.FeeService;

import com.fasterxml.jackson.databind.ObjectMapper;


class FeeControllerTest {


    private MockMvc mockMvc;


    @Mock
    private FeeService service;


    @InjectMocks
    private FeeController controller;


    private ObjectMapper objectMapper;



    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        objectMapper = new ObjectMapper();
    }





    @Test
    void saveFeeTest() throws Exception {


        Fee fee = new Fee();

        fee.setFeeId(1L);
        fee.setAmount(5000.0);
        fee.setFeeType("Tuition Fee");
        fee.setPaymentStatus("Paid");


        when(service.saveFee(any(Fee.class)))
                .thenReturn(fee);



        mockMvc.perform(post("/fees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(fee)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.feeType")
                .value("Tuition Fee"));



        verify(service)
                .saveFee(any(Fee.class));

    }





    @Test
    void getAllFeesTest() throws Exception {


        Fee fee = new Fee();

        fee.setFeeId(1L);
        fee.setFeeType("Transport Fee");


        when(service.getAllFees())
                .thenReturn(List.of(fee));



        mockMvc.perform(get("/fees"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllFees();

    }





    @Test
    void getFeeByIdTest() throws Exception {


        Fee fee = new Fee();

        fee.setFeeId(1L);
        fee.setAmount(3000.0);
        fee.setPaymentStatus("Pending");



        when(service.getFeeById(1L))
                .thenReturn(fee);



        mockMvc.perform(get("/fees/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus")
                .value("Pending"));



        verify(service)
                .getFeeById(1L);

    }





    @Test
    void updateFeeTest() throws Exception {


        Fee fee = new Fee();

        fee.setFeeId(1L);
        fee.setAmount(6000.0);
        fee.setPaymentStatus("Paid");



        when(service.updateFee(eq(1L),
                any(Fee.class)))
                .thenReturn(fee);



        mockMvc.perform(put("/fees/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(fee)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus")
                .value("Paid"));



        verify(service)
                .updateFee(eq(1L),
                any(Fee.class));

    }





    @Test
    void deleteFeeTest() throws Exception {


        doNothing()
        .when(service)
        .deleteFee(1L);



        mockMvc.perform(delete("/fees/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Fee Deleted Successfully"));



        verify(service)
                .deleteFee(1L);

    }





    @Test
    void getFeesByStudentIdTest() throws Exception {


        Fee fee = new Fee();

        fee.setFeeId(1L);
        fee.setFeeType("Exam Fee");



        when(service.getFeesByStudentId(10L))
                .thenReturn(List.of(fee));



        mockMvc.perform(get("/fees/student/10"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getFeesByStudentId(10L);

    }

}
