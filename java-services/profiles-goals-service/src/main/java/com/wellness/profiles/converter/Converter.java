package com.wellness.profiles.converter;

public interface Converter <S,D>{
    D convert(S source);
}
