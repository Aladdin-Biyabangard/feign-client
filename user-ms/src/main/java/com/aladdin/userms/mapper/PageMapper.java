package com.aladdin.userms.mapper;

import com.aladdin.userms.model.dto.CustomPage;
import org.springframework.data.domain.Page;

import java.util.function.Function;

public enum PageMapper {
    PAGE_MAPPER;

    public <E, D> CustomPage<D> toCustomPage(Page<E> data, Function<E, D> mapperFunction) {
        return new CustomPage<>(
                data.stream().map(mapperFunction).toList(),
                data.getNumber(),
                data.getSize()
        );
    }
}