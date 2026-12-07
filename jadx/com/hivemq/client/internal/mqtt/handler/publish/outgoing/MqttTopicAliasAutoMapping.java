package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import androidx.activity.l;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.Index;

/* JADX INFO: loaded from: classes5.dex */
public class MqttTopicAliasAutoMapping implements MqttTopicAliasMapping {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Index.Spec<Entry, String> INDEX_SPEC = new Index.Spec<>(new d());
    private static final byte OVERSIZE = 4;
    private static final byte OVERWRITE_COST_INC = 2;
    private static final byte OVERWRITE_COST_MAX = 126;
    private static final byte OVERWRITE_COST_MIN = 2;
    private static final byte RETAIN = 8;
    private long accessCounter;
    private byte fullOverwriteTries;

    @Nullable
    private Entry lowest;
    private byte overwriteTries;
    private final int topicAliasMaximum;

    @NotNull
    private final Index<Entry, String> map = new Index<>(INDEX_SPEC);
    private byte overwriteCost = 2;
    private byte fullOverwriteCost = 2;

    static class Entry {
        private long access;

        @Nullable
        Entry higher;

        @Nullable
        Entry lower;

        @NotNull
        final String topic;
        int topicAlias = 0;
        private long used = 1;

        Entry(@NotNull String str, long j10) {
            this.topic = str;
            this.access = j10;
        }

        void access(long j10) {
            this.topicAlias &= 65535;
            this.used = priority(j10) + 1;
            this.access = j10;
        }

        long priority(long j10) {
            return Math.max(this.used - Math.max((j10 - this.access) - 8, 0L), 0L);
        }

        void setNewTopicAlias(int i10) {
            this.topicAlias = i10 | 65536;
        }

        @NotNull
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("{topic='");
            sb2.append(this.topic);
            sb2.append('\'');
            if (this.topicAlias == 0) {
                str = "";
            } else {
                str = ", alias=" + (this.topicAlias & 65535);
            }
            sb2.append(str);
            sb2.append((this.topicAlias & 65536) != 0 ? ", new " : "");
            sb2.append(", used = ");
            sb2.append(this.used);
            sb2.append(", access = ");
            return l.a(sb2, this.access, '}');
        }
    }

    public MqttTopicAliasAutoMapping(int i10) {
        this.topicAliasMaximum = i10;
    }

    private void swapNewer(@NotNull Entry entry, long j10) {
        Entry entry2 = entry.higher;
        if (entry2 == null) {
            return;
        }
        Entry entry3 = entry.lower;
        long jPriority = entry.priority(j10);
        while (entry2.priority(j10) < jPriority) {
            if (entry.topicAlias == 0 && entry2.topicAlias != 0) {
                byte b10 = (byte) (this.overwriteTries + 1);
                this.overwriteTries = b10;
                byte b11 = this.overwriteCost;
                if (b10 < b11) {
                    return;
                }
                this.overwriteTries = (byte) 0;
                if (b11 < 126) {
                    this.overwriteCost = (byte) (b11 + ((byte) Math.min(2, 126 - b11)));
                }
                entry.setNewTopicAlias(entry2.topicAlias);
                entry2.topicAlias = 0;
            }
            Entry entry4 = entry2.higher;
            entry2.higher = entry;
            entry.lower = entry2;
            if (entry3 == null) {
                entry2.lower = null;
                this.lowest = entry2;
            } else {
                entry3.higher = entry2;
                entry2.lower = entry3;
            }
            if (entry4 == null) {
                entry.higher = null;
                return;
            }
            entry.higher = entry4;
            entry4.lower = entry;
            entry3 = entry2;
            entry2 = entry4;
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttTopicAliasMapping
    public int getTopicAliasMaximum() {
        return this.topicAliasMaximum;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttTopicAliasMapping
    public int onPublish(@NotNull MqttTopicImpl mqttTopicImpl) {
        long j10 = this.accessCounter + 1;
        this.accessCounter = j10;
        String string = mqttTopicImpl.toString();
        Entry entry = this.map.get(string);
        if (entry != null) {
            entry.access(j10);
            if (entry.topicAlias != 0) {
                byte b10 = this.overwriteCost;
                if (b10 > 2) {
                    this.overwriteCost = (byte) (b10 - 1);
                }
                byte b11 = this.fullOverwriteCost;
                if (b11 > 2) {
                    this.fullOverwriteCost = (byte) (b11 - 1);
                }
                Entry entry2 = entry.lower;
                if (entry2 == null) {
                    this.fullOverwriteTries = (byte) 0;
                } else if (entry2.topicAlias == 0) {
                    this.overwriteTries = (byte) 0;
                }
            }
            swapNewer(entry, j10);
            return entry.topicAlias;
        }
        Entry entry3 = new Entry(string, j10);
        if (this.map.size() < this.topicAliasMaximum + 4) {
            if (this.map.size() < this.topicAliasMaximum) {
                entry3.setNewTopicAlias(this.map.size() + 1);
            }
            this.map.put(entry3);
            Entry entry4 = this.lowest;
            if (entry4 != null) {
                entry3.higher = entry4;
                entry4.lower = entry3;
            }
        } else {
            Entry entry5 = this.lowest;
            if (entry3.priority(j10) <= entry5.priority(j10)) {
                return 0;
            }
            byte b12 = (byte) (this.fullOverwriteTries + 1);
            this.fullOverwriteTries = b12;
            byte b13 = this.fullOverwriteCost;
            if (b12 < b13) {
                return 0;
            }
            this.fullOverwriteTries = (byte) 0;
            if (b13 < 126) {
                this.fullOverwriteCost = (byte) (b13 + ((byte) Math.min(2, 126 - b13)));
            }
            int i10 = entry5.topicAlias;
            if (i10 != 0) {
                entry3.setNewTopicAlias(i10);
            }
            this.map.remove(entry5.topic);
            this.map.put(entry3);
            Entry entry6 = entry5.higher;
            entry3.higher = entry6;
            if (entry6 != null) {
                entry6.lower = entry3;
            }
        }
        this.lowest = entry3;
        swapNewer(entry3, j10);
        return entry3.topicAlias;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        for (Entry entry = this.lowest; entry != null; entry = entry.higher) {
            sb2.append("\n  ");
            sb2.append(entry);
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}