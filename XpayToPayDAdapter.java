public class XpayToPayDAdapter implements PayD {
    private Xpay xpay;

    public XpayToPayDAdapter(Xpay xpay) {
        this.xpay = xpay;
    }

    @Override
    public long getCreditCardNo() {
        return Long.parseLong(xpay.getCreditCardNo()); // แปลง String -> long
    }

    @Override
    public void setCreditCardNo(long creditCardNo) {
        xpay.setCreditCardNo(String.valueOf(creditCardNo)); // แปลง long -> String
    }

    @Override
    public String getCardOwnerName() {
        return xpay.getCustomerName();
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        xpay.setCustomerName(cardOwnerName);
    }

    @Override
    public String getCardExpMonthYear() {
        return xpay.getCardExpMonth() + "/" + xpay.getCardExpYear(); // จับเดือนกับปีมาต่อกัน
    }

    @Override
    public void setCardExpMonthYear(String cardExpMonthYear) {
        // Simple split assuming format "MM/YY"
        if (cardExpMonthYear != null && cardExpMonthYear.contains("/")) {
            String[] parts = cardExpMonthYear.split("/"); // หั่น String คืนเป็นเดือนกับปี
            xpay.setCardExpMonth(parts[0]);
            xpay.setCardExpYear(parts[1]);
        }
    }

    @Override
    public Integer getCVVNo() {
        return xpay.getCardCVVNo().intValue(); // แปลง Short -> Integer
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        xpay.setCardCVVNo(cVVNo.shortValue()); // แปลง Integer -> Short
    }

    @Override
    public Double getTotalAmount() {
        return xpay.getAmount();
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        xpay.setAmount(totalAmount);
    }
}