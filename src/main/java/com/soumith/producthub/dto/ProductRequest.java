package com.soumith.producthub.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank(message = "Title is required")
    @Size(max = 140, message = "Title cannot exceed 140 characters")
    String title,

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    @Digits(integer = 10, fraction = 2, message = "Price supports up to 2 decimal places")
    BigDecimal price,

    @NotBlank(message = "Category is required")
    @Size(max = 80)
    String category,

    @NotBlank(message = "Description is required")
    @Size(max = 1200)
    String description,

    @Pattern(regexp = "^(https?://).+|^$", message = "Image URL must start with http:// or https://")
    @Size(max = 500)
    String imageUrl
) { }
