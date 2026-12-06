package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.common.util.zzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class zzd extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();
    private final String mClassName;
    private final int mVersionCode;
    private final Parcel zzaTX;
    private final int zzaTY = 2;
    private int zzaTZ;
    private final FieldMappingDictionary zzaTv;
    private int zzaUa;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(int i, Parcel parcel, FieldMappingDictionary fieldMappingDictionary) {
        this.mVersionCode = i;
        this.zzaTX = (Parcel) zzac.zzC(parcel);
        this.zzaTv = fieldMappingDictionary;
        this.mClassName = fieldMappingDictionary == null ? null : fieldMappingDictionary.getRootClassName();
        this.zzaTZ = 2;
    }

    private static SparseArray<Map.Entry<String, FastJsonResponse.Field<?, ?>>> zzZ(Map<String, FastJsonResponse.Field<?, ?>> map) {
        SparseArray<Map.Entry<String, FastJsonResponse.Field<?, ?>>> sparseArray = new SparseArray<>();
        for (Map.Entry<String, FastJsonResponse.Field<?, ?>> entry : map.entrySet()) {
            sparseArray.put(entry.getValue().getSafeParcelableFieldId(), entry);
        }
        return sparseArray;
    }

    private void zza(StringBuilder sb, int i, Object obj) {
        String zzdh;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                zzdh = zzp.zzdh(obj.toString());
                break;
            case 8:
                sb.append("\"");
                zzdh = com.google.android.gms.common.util.zzc.encode((byte[]) obj);
                break;
            case 9:
                sb.append("\"");
                zzdh = com.google.android.gms.common.util.zzc.zzs((byte[]) obj);
                break;
            case 10:
                zzq.zza(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i);
                throw new IllegalArgumentException(sb2.toString());
        }
        sb.append(zzdh);
        sb.append("\"");
    }

    private void zza(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Parcel parcel, int i) {
        Object valueOf;
        switch (field.getTypeOut()) {
            case 0:
                valueOf = Integer.valueOf(com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, i));
                break;
            case 1:
                valueOf = com.google.android.gms.common.internal.safeparcel.zzb.zzk(parcel, i);
                break;
            case 2:
                valueOf = Long.valueOf(com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, i));
                break;
            case 3:
                valueOf = Float.valueOf(com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, i));
                break;
            case 4:
                valueOf = Double.valueOf(com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, i));
                break;
            case 5:
                valueOf = com.google.android.gms.common.internal.safeparcel.zzb.zzp(parcel, i);
                break;
            case 6:
                valueOf = Boolean.valueOf(com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, i));
                break;
            case 7:
                valueOf = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, i);
                break;
            case 8:
            case 9:
                valueOf = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, i);
                break;
            case 10:
                valueOf = zzx(com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, i));
                break;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                int typeOut = field.getTypeOut();
                StringBuilder sb2 = new StringBuilder(36);
                sb2.append("Unknown field out type = ");
                sb2.append(typeOut);
                throw new IllegalArgumentException(sb2.toString());
        }
        zzb(sb, field, getOriginalValue(field, valueOf));
    }

    private void zza(StringBuilder sb, String str, FastJsonResponse.Field<?, ?> field, Parcel parcel, int i) {
        sb.append("\"");
        sb.append(str);
        sb.append("\":");
        if (field.hasConverter()) {
            zza(sb, field, parcel, i);
        } else {
            zzb(sb, field, parcel, i);
        }
    }

    private void zza(StringBuilder sb, Map<String, FastJsonResponse.Field<?, ?>> map, Parcel parcel) {
        SparseArray<Map.Entry<String, FastJsonResponse.Field<?, ?>>> zzZ = zzZ(map);
        sb.append('{');
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            Map.Entry<String, FastJsonResponse.Field<?, ?>> entry = zzZ.get(com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz));
            if (entry != null) {
                if (z) {
                    sb.append(",");
                }
                zza(sb, entry.getKey(), entry.getValue(), parcel, zzdz);
                z = true;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            sb.append('}');
            return;
        }
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("Overread allowed size end=");
        sb2.append(zzdA);
        throw new zzb.zza(sb2.toString(), parcel);
    }

    private void zzb(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Parcel parcel, int i) {
        Object zzk;
        String zzdh;
        String str;
        if (field.isTypeOutArray()) {
            sb.append("[");
            switch (field.getTypeOut()) {
                case 0:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, i));
                    break;
                case 1:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzy(parcel, i));
                    break;
                case 2:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzx(parcel, i));
                    break;
                case 3:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzz(parcel, i));
                    break;
                case 4:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzA(parcel, i));
                    break;
                case 5:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzB(parcel, i));
                    break;
                case 6:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzv(parcel, i));
                    break;
                case 7:
                    com.google.android.gms.common.util.zzb.zza(sb, com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, i));
                    break;
                case 8:
                case 9:
                case 10:
                    throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                case 11:
                    Parcel[] zzH = com.google.android.gms.common.internal.safeparcel.zzb.zzH(parcel, i);
                    int length = zzH.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (i2 > 0) {
                            sb.append(",");
                        }
                        zzH[i2].setDataPosition(0);
                        zza(sb, field.getConcreteTypeFieldMappingFromDictionary(), zzH[i2]);
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown field type out.");
            }
            str = "]";
        } else {
            switch (field.getTypeOut()) {
                case 0:
                    sb.append(com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, i));
                    return;
                case 1:
                    zzk = com.google.android.gms.common.internal.safeparcel.zzb.zzk(parcel, i);
                    sb.append(zzk);
                    return;
                case 2:
                    sb.append(com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, i));
                    return;
                case 3:
                    sb.append(com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, i));
                    return;
                case 4:
                    sb.append(com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, i));
                    return;
                case 5:
                    zzk = com.google.android.gms.common.internal.safeparcel.zzb.zzp(parcel, i);
                    sb.append(zzk);
                    return;
                case 6:
                    sb.append(com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, i));
                    return;
                case 7:
                    String zzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, i);
                    sb.append("\"");
                    zzdh = zzp.zzdh(zzq);
                    sb.append(zzdh);
                    sb.append("\"");
                    return;
                case 8:
                    byte[] zzt = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, i);
                    sb.append("\"");
                    zzdh = com.google.android.gms.common.util.zzc.encode(zzt);
                    sb.append(zzdh);
                    sb.append("\"");
                    return;
                case 9:
                    byte[] zzt2 = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, i);
                    sb.append("\"");
                    zzdh = com.google.android.gms.common.util.zzc.zzs(zzt2);
                    sb.append(zzdh);
                    sb.append("\"");
                    return;
                case 10:
                    Bundle zzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, i);
                    Set<String> keySet = zzs.keySet();
                    keySet.size();
                    sb.append("{");
                    boolean z = true;
                    for (String str2 : keySet) {
                        if (!z) {
                            sb.append(",");
                        }
                        sb.append("\"");
                        sb.append(str2);
                        sb.append("\"");
                        sb.append(":");
                        sb.append("\"");
                        sb.append(zzp.zzdh(zzs.getString(str2)));
                        sb.append("\"");
                        z = false;
                    }
                    str = "}";
                    break;
                case 11:
                    Parcel zzG = com.google.android.gms.common.internal.safeparcel.zzb.zzG(parcel, i);
                    zzG.setDataPosition(0);
                    zza(sb, field.getConcreteTypeFieldMappingFromDictionary(), zzG);
                    return;
                default:
                    throw new IllegalStateException("Unknown field type out");
            }
        }
        sb.append(str);
    }

    private void zzb(StringBuilder sb, FastJsonResponse.Field<?, ?> field, Object obj) {
        if (field.isTypeInArray()) {
            zzb(sb, field, (ArrayList) obj);
        } else {
            zza(sb, field.getTypeIn(), obj);
        }
    }

    private void zzb(StringBuilder sb, FastJsonResponse.Field<?, ?> field, ArrayList<?> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            zza(sb, field.getTypeIn(), arrayList.get(i));
        }
        sb.append("]");
    }

    public static HashMap<String, String> zzx(Bundle bundle) {
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str : bundle.keySet()) {
            hashMap.put(str, bundle.getString(str));
        }
        return hashMap;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        FieldMappingDictionary fieldMappingDictionary = this.zzaTv;
        if (fieldMappingDictionary == null) {
            return null;
        }
        return fieldMappingDictionary.getFieldMapping(this.mClassName);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        zzac.zzb(this.zzaTv, "Cannot convert to JSON on client side.");
        Parcel zzAs = zzAs();
        zzAs.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        zza(sb, this.zzaTv.getFieldMapping(this.mClassName), zzAs);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public Parcel zzAs() {
        int i = this.zzaTZ;
        if (i != 0) {
            if (i == 1) {
                com.google.android.gms.common.internal.safeparcel.zzc.zzK(this.zzaTX, this.zzaUa);
            }
            return this.zzaTX;
        }
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(this.zzaTX);
        this.zzaUa = zzdB;
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(this.zzaTX, zzdB);
        this.zzaTZ = 2;
        return this.zzaTX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldMappingDictionary zzAt() {
        int i = this.zzaTY;
        if (i != 0) {
            if (i != 1 && i != 2) {
                int i2 = this.zzaTY;
                StringBuilder sb = new StringBuilder(34);
                sb.append("Invalid creation type: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            }
            return this.zzaTv;
        }
        return null;
    }
}
