package com.example.motel.validators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class RoomRentalValidator {
    private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd-MM-uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private static final String NAME_REGEX = "^[\\p{L}]+(?:\\s+[\\p{L}]+)*$";
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    private static final ArrayList<String> ALLOWED_PAYMENT_METHODS = new ArrayList<>();

    static {
        ALLOWED_PAYMENT_METHODS.add("Theo tháng");
        ALLOWED_PAYMENT_METHODS.add("Theo quý");
        ALLOWED_PAYMENT_METHODS.add("Theo năm");
    }

    private RoomRentalValidator() {
    }

    public static ArrayList<String> validate(
            String nameRenter,
            String phone,
            String dateStart,
            String paymentMethod,
            String note) {
        ArrayList<String> errors = new ArrayList<>();

        if (nameRenter == null || nameRenter.isEmpty()) {
            errors.add("Tên người thuê trọ là bắt buộc.");
        } else {
            String cleanName = nameRenter.trim();
            if (cleanName.length() < 5 || cleanName.length() > 50) {
                errors.add("Tên người thuê trọ phải từ 5 đến 50 ký tự.");
            } else if (!cleanName.matches(NAME_REGEX)) {
                errors.add("Tên người thuê trọ không được chứa số hoặc ký tự đặc biệt.");
            }
        }

        if (phone == null || phone.isEmpty()) {
            errors.add("Số điện thoại là bắt buộc.");
        } else {
            String cleanPhone = phone.trim();
            if (!cleanPhone.matches(PHONE_REGEX)) {
                errors.add("Số điện thoại phải gồm đúng 10 chữ số.");
            }
        }

        if (dateStart == null || dateStart.isEmpty()) {
            errors.add("Ngày bắt đầu thuê là bắt buộc.");
        } else {
            String cleanDate = dateStart.trim();
            LocalDate parsedDate = parseDate(cleanDate);
            if (parsedDate == null) {
                errors.add("Ngày bắt đầu thuê phải đúng định dạng dd-mm-yyyy.");
            } else if (parsedDate.isBefore(LocalDate.now())) {
                errors.add("Ngày bắt đầu thuê không được là ngày trong quá khứ.");
            }
        }

        if (paymentMethod == null || paymentMethod.isEmpty()) {
            errors.add("Hình thức thanh toán là bắt buộc.");
        } else {
            String cleanPayment = paymentMethod.trim();

            if (!ALLOWED_PAYMENT_METHODS.contains(cleanPayment)) {
                errors.add("Hình thức thanh toán chỉ được chọn: Theo tháng, Theo quý hoặc Theo năm.");
            }
        }

        if (note.trim() != null && note.trim().length() > 200) {
            errors.add("Ghi chú không được vượt quá 200 ký tự.");
        }

        return errors;
    }

    public static LocalDate parseDate(String date) {
        if (date == null || date.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(date.trim(), DD_MM_YYYY);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
