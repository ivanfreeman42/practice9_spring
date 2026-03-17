import lombok.Builder;

@Builder
public static class CheckoutRequest {
    private long orderId;
    private String userEmail;
    private BigDecimal total;
}
CheckoutRequest req = CheckoutRequest.builder()
        .orderId(123L)
        .userEmail("user@example.com")
        .total(BigDecimal.valueOf(99.9))
        .build();

