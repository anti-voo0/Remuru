package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlp {

    @q0
    private zza[] addressComponents;

    @q0
    private String businessStatus;

    @q0
    private Boolean curbsidePickup;

    @q0
    private zzd currentOpeningHours;

    @q0
    private Boolean delivery;

    @q0
    private Boolean dineIn;

    @q0
    private zzb editorialSummary;

    @q0
    private String formattedAddress;

    @q0
    private zzc geometry;

    @q0
    private String icon;

    @q0
    private String iconBackgroundColor;

    @q0
    private String iconMaskBaseUri;

    @q0
    private String internationalPhoneNumber;

    @q0
    private String name;

    @q0
    private zzd openingHours;

    @q0
    private zze[] photos;

    @q0
    private String placeId;

    @q0
    private zzf plusCode;

    @q0
    private Integer priceLevel;

    @q0
    private Double rating;

    @q0
    private Boolean reservable;

    @q0
    private zzd[] secondaryOpeningHours;

    @q0
    private Boolean servesBeer;

    @q0
    private Boolean servesBreakfast;

    @q0
    private Boolean servesBrunch;

    @q0
    private Boolean servesDinner;

    @q0
    private Boolean servesLunch;

    @q0
    private Boolean servesVegetarianFood;

    @q0
    private Boolean servesWine;

    @q0
    private Boolean takeout;

    @q0
    private String[] types;

    @q0
    private Integer userRatingsTotal;

    @q0
    private Integer utcOffset;

    @q0
    private String website;

    @q0
    private Boolean wheelchairAccessibleEntrance;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zza {

        @q0
        private String longName;

        @q0
        private String shortName;

        @q0
        private String[] types;

        zza() {
        }

        @q0
        final String zza() {
            return this.longName;
        }

        @q0
        final String zzb() {
            return this.shortName;
        }

        final k6 zzc() {
            String[] strArr = this.types;
            return strArr != null ? k6.E(strArr) : k6.I();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zzb {

        @q0
        private String language;

        @q0
        private String overview;

        zzb() {
        }

        @q0
        final String zza() {
            return this.language;
        }

        @q0
        final String zzb() {
            return this.overview;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zzc {

        @q0
        private zza location;

        @q0
        private zzb viewport;

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
        class zza {

            @q0
            private Double lat;

            @q0
            private Double lng;

            zza() {
            }

            @q0
            final Double zza() {
                return this.lat;
            }

            @q0
            final Double zzb() {
                return this.lng;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
        class zzb {

            @q0
            private zza northeast;

            @q0
            private zza southwest;

            zzb() {
            }

            @q0
            final zza zza() {
                return this.northeast;
            }

            @q0
            final zza zzb() {
                return this.southwest;
            }
        }

        zzc() {
        }

        @q0
        final zza zza() {
            return this.location;
        }

        @q0
        final zzb zzb() {
            return this.viewport;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zzd {

        @q0
        private zza[] periods;

        @q0
        private zzb[] specialDays;

        @q0
        private String type;

        @q0
        private String[] weekdayText;

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
        class zza {

            @q0
            private zzc close;

            @q0
            private zzc open;

            zza() {
            }

            @q0
            final zzc zza() {
                return this.close;
            }

            @q0
            final zzc zzb() {
                return this.open;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
        class zzb {

            @q0
            private String date;

            @q0
            private Boolean exceptionalHours;

            zzb() {
            }

            @q0
            final String zza() {
                return this.date;
            }

            @q0
            final Boolean zzb() {
                return this.exceptionalHours;
            }
        }

        /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
        class zzc {

            @q0
            private String date;

            @q0
            private Integer day;

            @q0
            private String time;

            @q0
            private Boolean truncated;

            zzc() {
            }

            @q0
            final Integer zza() {
                return this.day;
            }

            @q0
            final String zzb() {
                return this.time;
            }

            @q0
            final String zzc() {
                return this.date;
            }

            @q0
            final Boolean zzd() {
                return this.truncated;
            }
        }

        zzd() {
        }

        final k6 zza() {
            zza[] zzaVarArr = this.periods;
            return zzaVarArr != null ? k6.E(zzaVarArr) : k6.I();
        }

        final k6 zzb() {
            String[] strArr = this.weekdayText;
            return strArr != null ? k6.E(strArr) : k6.I();
        }

        @q0
        final String zzc() {
            return this.type;
        }

        final k6 zzd() {
            zzb[] zzbVarArr = this.specialDays;
            return zzbVarArr != null ? k6.E(zzbVarArr) : k6.I();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zze {

        @q0
        private Integer height;

        @q0
        private String[] htmlAttributions;

        @q0
        private String photoReference;

        @q0
        private Integer width;

        zze() {
        }

        @q0
        final Integer zza() {
            return this.height;
        }

        @q0
        final Integer zzb() {
            return this.width;
        }

        @q0
        final String zzc() {
            return this.photoReference;
        }

        final k6 zzd() {
            String[] strArr = this.htmlAttributions;
            return strArr != null ? k6.E(strArr) : k6.I();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zzf {

        @q0
        private String compoundCode;

        @q0
        private String globalCode;

        zzf() {
        }

        @q0
        final String zza() {
            return this.compoundCode;
        }

        @q0
        final String zzb() {
            return this.globalCode;
        }
    }

    zzlp() {
    }

    @q0
    final Boolean zzA() {
        return this.servesWine;
    }

    @q0
    final Boolean zzB() {
        return this.takeout;
    }

    final k6 zzC() {
        String[] strArr = this.types;
        return strArr != null ? k6.E(strArr) : k6.I();
    }

    @q0
    final Integer zzD() {
        return this.userRatingsTotal;
    }

    @q0
    final Integer zzE() {
        return this.utcOffset;
    }

    @q0
    final String zzF() {
        return this.website;
    }

    final k6 zza() {
        zza[] zzaVarArr = this.addressComponents;
        return zzaVarArr != null ? k6.E(zzaVarArr) : k6.I();
    }

    @q0
    final String zzb() {
        return this.businessStatus;
    }

    @q0
    final Boolean zzc() {
        return this.curbsidePickup;
    }

    @q0
    final zzd zzd() {
        return this.currentOpeningHours;
    }

    @q0
    final Boolean zze() {
        return this.delivery;
    }

    @q0
    final Boolean zzf() {
        return this.dineIn;
    }

    @q0
    final zzb zzg() {
        return this.editorialSummary;
    }

    @q0
    final String zzh() {
        return this.formattedAddress;
    }

    @q0
    final zzc zzi() {
        return this.geometry;
    }

    @q0
    final String zzj() {
        return this.iconBackgroundColor;
    }

    @q0
    final String zzk() {
        return this.iconMaskBaseUri;
    }

    @q0
    final String zzl() {
        return this.internationalPhoneNumber;
    }

    @q0
    final String zzm() {
        return this.name;
    }

    @q0
    final zzd zzn() {
        return this.openingHours;
    }

    final k6 zzo() {
        zze[] zzeVarArr = this.photos;
        return zzeVarArr != null ? k6.E(zzeVarArr) : k6.I();
    }

    @q0
    final String zzp() {
        return this.placeId;
    }

    @q0
    final zzf zzq() {
        return this.plusCode;
    }

    @q0
    final Integer zzr() {
        return this.priceLevel;
    }

    @q0
    final Double zzs() {
        return this.rating;
    }

    @q0
    final Boolean zzt() {
        return this.reservable;
    }

    final k6 zzu() {
        zzd[] zzdVarArr = this.secondaryOpeningHours;
        return zzdVarArr != null ? k6.E(zzdVarArr) : k6.I();
    }

    @q0
    final Boolean zzv() {
        return this.servesBeer;
    }

    @q0
    final Boolean zzw() {
        return this.servesBreakfast;
    }

    @q0
    final Boolean zzx() {
        return this.servesDinner;
    }

    @q0
    final Boolean zzy() {
        return this.servesLunch;
    }

    @q0
    final Boolean zzz() {
        return this.servesVegetarianFood;
    }
}