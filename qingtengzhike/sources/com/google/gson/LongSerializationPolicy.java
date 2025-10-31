package com.google.gson;

/* loaded from: classes.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC1911i serialize(Long l6) {
            return new C1928m(l6);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC1911i serialize(Long l6) {
            return new C1928m(String.valueOf(l6));
        }
    };

    public abstract AbstractC1911i serialize(Long l6);
}
