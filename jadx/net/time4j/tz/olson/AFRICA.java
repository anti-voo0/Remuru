package net.time4j.tz.olson;

import androidx.camera.camera2.internal.q2;
import fc.a;

/* JADX INFO: loaded from: classes7.dex */
public enum AFRICA implements a {
    ABIDJAN("Abidjan", "CI"),
    ACCRA("Accra", "GH"),
    ADDIS_ABABA("Addis_Ababa", "ET"),
    ALGIERS("Algiers", "DZ"),
    ASMARA("Asmara", "ER"),
    BAMAKO("Bamako", "ML"),
    BANGUI("Bangui", "CF"),
    BANJUL("Banjul", "GM"),
    BISSAU("Bissau", "GW"),
    BLANTYRE("Blantyre", "MW"),
    BRAZZAVILLE("Brazzaville", "CG"),
    BUJUMBURA("Bujumbura", "BI"),
    CAIRO("Cairo", "EG"),
    CASABLANCA("Casablanca", "MA"),
    CEUTA("Ceuta", "ES"),
    CONAKRY("Conakry", "GN"),
    DAKAR("Dakar", "SN"),
    DAR_ES_SALAAM("Dar_es_Salaam", "TZ"),
    DJIBOUTI("Djibouti", "DJ"),
    DOUALA("Douala", "CM"),
    EL_AAIUN("El_Aaiun", "EH"),
    FREETOWN("Freetown", "SL"),
    GABORONE("Gaborone", "BW"),
    HARARE("Harare", "ZW"),
    JOHANNESBURG("Johannesburg", "ZA"),
    JUBA("Juba", "SS"),
    KAMPALA("Kampala", "UG"),
    KHARTOUM("Khartoum", "SD"),
    KIGALI("Kigali", "RW"),
    KINSHASA("Kinshasa", "CD"),
    LAGOS("Lagos", "NG"),
    LIBREVILLE("Libreville", "GA"),
    LOME("Lome", "TG"),
    LUANDA("Luanda", "AO"),
    LUBUMBASHI("Lubumbashi", "CD"),
    LUSAKA("Lusaka", "ZM"),
    MALABO("Malabo", "GQ"),
    MAPUTO("Maputo", "MZ"),
    MASERU("Maseru", "LS"),
    MBABANE("Mbabane", "SZ"),
    MOGADISHU("Mogadishu", "SO"),
    MONROVIA("Monrovia", "LR"),
    NAIROBI("Nairobi", "KE"),
    NDJAMENA("Ndjamena", "TD"),
    NIAMEY("Niamey", "NE"),
    NOUAKCHOTT("Nouakchott", "MR"),
    OUAGADOUGOU("Ouagadougou", "BF"),
    PORTO_NOVO("Porto-Novo", "BJ"),
    SAO_TOME("Sao_Tome", "ST"),
    TRIPOLI("Tripoli", "LY"),
    TUNIS("Tunis", "TN"),
    WINDHOEK("Windhoek", "NA");

    private final String city;
    private final String country;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f114376id;

    AFRICA(String str, String str2) {
        this.f114376id = q2.a("Africa/", str);
        this.city = str;
        this.country = str2;
    }

    @Override // fc.a
    public String a() {
        return this.city;
    }

    @Override // net.time4j.tz.k
    public String b() {
        return this.f114376id;
    }

    @Override // fc.a
    public String c() {
        return this.country;
    }

    @Override // fc.a
    public String d() {
        return "Africa";
    }
}