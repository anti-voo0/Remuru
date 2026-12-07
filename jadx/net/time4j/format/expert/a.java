package net.time4j.format.expert;

import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: AmbivalentValueException.java */
/* JADX INFO: loaded from: classes7.dex */
class a extends ChronoException {
    private static final long serialVersionUID = -4315329288187364457L;

    a(net.time4j.engine.q<?> qVar) {
        super(net.time4j.g0.a(qVar, new StringBuilder("Duplicate element parsed with different values: ")));
    }
}