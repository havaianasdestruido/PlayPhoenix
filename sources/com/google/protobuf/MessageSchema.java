package com.google.protobuf;

import com.google.protobuf.ArrayDecoders;
import com.google.protobuf.ByteString;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class MessageSchema<T> implements Schema<T> {
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;

    private MessageSchema(int[] buffer, Object[] objects, int minFieldNumber, int maxFieldNumber, MessageLite defaultInstance, boolean proto3, boolean useCachedSizeField, int[] intArray, int checkInitialized, int mapFieldPositions, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = buffer;
        this.objects = objects;
        this.minFieldNumber = minFieldNumber;
        this.maxFieldNumber = maxFieldNumber;
        this.lite = defaultInstance instanceof GeneratedMessageLite;
        this.proto3 = proto3;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(defaultInstance);
        this.useCachedSizeField = useCachedSizeField;
        this.intArray = intArray;
        this.checkInitializedCount = checkInitialized;
        this.repeatedFieldOffsetStart = mapFieldPositions;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = defaultInstance;
        this.mapFieldSchema = mapFieldSchema;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> MessageSchema<T> newSchema(Class<T> messageClass, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        if (messageInfo instanceof RawMessageInfo) {
            return newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
        }
        return newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <T> com.google.protobuf.MessageSchema<T> newSchemaForRawMessageInfo(com.google.protobuf.RawMessageInfo r36, com.google.protobuf.NewInstanceSchema r37, com.google.protobuf.ListFieldSchema r38, com.google.protobuf.UnknownFieldSchema<?, ?> r39, com.google.protobuf.ExtensionSchema<?> r40, com.google.protobuf.MapFieldSchema r41) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.newSchemaForRawMessageInfo(com.google.protobuf.RawMessageInfo, com.google.protobuf.NewInstanceSchema, com.google.protobuf.ListFieldSchema, com.google.protobuf.UnknownFieldSchema, com.google.protobuf.ExtensionSchema, com.google.protobuf.MapFieldSchema):com.google.protobuf.MessageSchema");
    }

    private static Field reflectField(Class<?> messageClass, String fieldName) {
        try {
            return messageClass.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = messageClass.getDeclaredFields();
            for (Field field : declaredFields) {
                if (fieldName.equals(field.getName())) {
                    return field;
                }
            }
            String name = messageClass.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(fieldName).length() + 40 + String.valueOf(name).length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(fieldName);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        int i;
        boolean z = messageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = messageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i2++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i3++;
            }
        }
        int[] iArr2 = i2 > 0 ? new int[i2] : null;
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] checkInitialized = messageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < fields.length) {
            FieldInfo fieldInfo2 = fields[i4];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i5, z, objArr);
            if (i6 < checkInitialized.length && checkInitialized[i6] == fieldNumber3) {
                checkInitialized[i6] = i5;
                i6++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i7] = i5;
                i7++;
                i = i5;
            } else if (fieldInfo2.getType().id() < 18 || fieldInfo2.getType().id() > 49) {
                i = i5;
            } else {
                i = i5;
                iArr3[i8] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                i8++;
            }
            i4++;
            i5 = i + 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, fieldNumber, fieldNumber2, messageInfo.getDefaultInstance(), z, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static void storeFieldData(FieldInfo fi, int[] buffer, int bufferIndex, boolean proto3, Object[] objects) {
        int objectFieldOffset;
        int id;
        int objectFieldOffset2;
        int i;
        OneofInfo oneof = fi.getOneof();
        if (oneof != null) {
            objectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
            id = fi.getType().id() + 51;
            objectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(oneof.getCaseField());
            i = 0;
        } else {
            FieldType type = fi.getType();
            objectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fi.getField());
            id = type.id();
            if (!proto3 && !type.isList() && !type.isMap()) {
                objectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(fi.getPresenceField());
                i = Integer.numberOfTrailingZeros(fi.getPresenceMask());
            } else if (fi.getCachedSizeField() == null) {
                objectFieldOffset2 = 0;
                i = 0;
            } else {
                objectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(fi.getCachedSizeField());
                i = 0;
            }
        }
        buffer[bufferIndex] = fi.getFieldNumber();
        buffer[bufferIndex + 1] = (fi.isRequired() ? 268435456 : 0) | (fi.isEnforceUtf8() ? 536870912 : 0) | (id << 20) | objectFieldOffset;
        buffer[bufferIndex + 2] = objectFieldOffset2 | (i << 20);
        Class<?> messageFieldClass = fi.getMessageFieldClass();
        if (fi.getMapDefaultEntry() != null) {
            int i2 = (bufferIndex / 3) * 2;
            objects[i2] = fi.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objects[i2 + 1] = messageFieldClass;
            } else if (fi.getEnumVerifier() != null) {
                objects[i2 + 1] = fi.getEnumVerifier();
            }
        } else if (messageFieldClass != null) {
            objects[((bufferIndex / 3) * 2) + 1] = messageFieldClass;
        } else if (fi.getEnumVerifier() != null) {
            objects[((bufferIndex / 3) * 2) + 1] = fi.getEnumVerifier();
        }
    }

    @Override // com.google.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(T message, T other) {
        int length = this.buffer.length;
        for (int i = 0; i < length; i += 3) {
            if (!equals(message, other, i)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(message).equals(this.unknownFieldSchema.getFromMessage(other))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(message).equals(this.extensionSchema.getExtensions(other));
        }
        return true;
    }

    private boolean equals(T message, T other, int pos) {
        int typeAndOffsetAt = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffsetAt);
        switch (type(typeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(message, other, pos) && Double.doubleToLongBits(UnsafeUtil.getDouble(message, offset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(other, offset));
            case 1:
                return arePresentForEquals(message, other, pos) && Float.floatToIntBits(UnsafeUtil.getFloat(message, offset)) == Float.floatToIntBits(UnsafeUtil.getFloat(other, offset));
            case 2:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);
            case 3:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);
            case 4:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 5:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);
            case 6:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 7:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getBoolean(message, offset) == UnsafeUtil.getBoolean(other, offset);
            case 8:
                return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 9:
                return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 10:
                return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 11:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 12:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 13:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 14:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);
            case 15:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getInt(message, offset) == UnsafeUtil.getInt(other, offset);
            case 16:
                return arePresentForEquals(message, other, pos) && UnsafeUtil.getLong(message, offset) == UnsafeUtil.getLong(other, offset);
            case 17:
                return arePresentForEquals(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(message, other, pos) && SchemaUtil.safeEquals(UnsafeUtil.getObject(message, offset), UnsafeUtil.getObject(other, offset));
            default:
                return true;
        }
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(T message) {
        int length = this.buffer.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i2);
            int numberAt = numberAt(i2);
            long offset = offset(typeAndOffsetAt);
            switch (type(typeAndOffsetAt)) {
                case 0:
                    i = (i * 53) + Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(message, offset)));
                    break;
                case 1:
                    i = (i * 53) + Float.floatToIntBits(UnsafeUtil.getFloat(message, offset));
                    break;
                case 2:
                    i = (i * 53) + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                    break;
                case 3:
                    i = (i * 53) + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                    break;
                case 4:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 5:
                    i = (i * 53) + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                    break;
                case 6:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 7:
                    i = (i * 53) + Internal.hashBoolean(UnsafeUtil.getBoolean(message, offset));
                    break;
                case 8:
                    i = (i * 53) + ((String) UnsafeUtil.getObject(message, offset)).hashCode();
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(message, offset);
                    i = (i * 53) + (object != null ? object.hashCode() : 37);
                    break;
                case 10:
                    i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 11:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 12:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 13:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 14:
                    i = (i * 53) + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                    break;
                case 15:
                    i = (i * 53) + UnsafeUtil.getInt(message, offset);
                    break;
                case 16:
                    i = (i * 53) + Internal.hashLong(UnsafeUtil.getLong(message, offset));
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(message, offset);
                    i = (i * 53) + (object2 != null ? object2.hashCode() : 37);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 50:
                    i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 51:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(message, offset)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Float.floatToIntBits(oneofFloatAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashBoolean(oneofBooleanAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + ((String) UnsafeUtil.getObject(message, offset)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, numberAt, i2)) {
                        i = (i * 53) + UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i * 53) + this.unknownFieldSchema.getFromMessage(message).hashCode();
        if (this.hasExtensions) {
            return (hashCode * 53) + this.extensionSchema.getExtensions(message).hashCode();
        }
        return hashCode;
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, T other) {
        if (other == null) {
            throw null;
        }
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(message, other, i);
        }
        if (!this.proto3) {
            SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, message, other);
            if (this.hasExtensions) {
                SchemaUtil.mergeExtensions(this.extensionSchema, message, other);
            }
        }
    }

    private void mergeSingleField(T message, T other, int pos) {
        int typeAndOffsetAt = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffsetAt);
        int numberAt = numberAt(pos);
        switch (type(typeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putDouble(message, offset, UnsafeUtil.getDouble(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 1:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putFloat(message, offset, UnsafeUtil.getFloat(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 2:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 3:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 4:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 5:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 6:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 7:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putBoolean(message, offset, UnsafeUtil.getBoolean(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 8:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 9:
                mergeMessage(message, other, pos);
                return;
            case 10:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 11:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 12:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 13:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 14:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 15:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putInt(message, offset, UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 16:
                if (isFieldPresent(other, pos)) {
                    UnsafeUtil.putLong(message, offset, UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    return;
                }
                return;
            case 17:
                mergeMessage(message, other, pos);
                return;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(message, other, offset);
                return;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, message, other, offset);
                return;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(other, numberAt, pos)) {
                    UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                    setOneofPresent(message, numberAt, pos);
                    return;
                }
                return;
            case 60:
                mergeOneofMessage(message, other, pos);
                return;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(other, numberAt, pos)) {
                    UnsafeUtil.putObject(message, offset, UnsafeUtil.getObject(other, offset));
                    setOneofPresent(message, numberAt, pos);
                    return;
                }
                return;
            case 68:
                mergeOneofMessage(message, other, pos);
                return;
            default:
                return;
        }
    }

    private void mergeMessage(T message, T other, int pos) {
        long offset = offset(typeAndOffsetAt(pos));
        if (!isFieldPresent(other, pos)) {
            return;
        }
        Object object = UnsafeUtil.getObject(message, offset);
        Object object2 = UnsafeUtil.getObject(other, offset);
        if (object != null && object2 != null) {
            UnsafeUtil.putObject(message, offset, Internal.mergeMessage(object, object2));
            setFieldPresent(message, pos);
        } else if (object2 != null) {
            UnsafeUtil.putObject(message, offset, object2);
            setFieldPresent(message, pos);
        }
    }

    private void mergeOneofMessage(T message, T other, int pos) {
        int typeAndOffsetAt = typeAndOffsetAt(pos);
        int numberAt = numberAt(pos);
        long offset = offset(typeAndOffsetAt);
        if (!isOneofPresent(other, numberAt, pos)) {
            return;
        }
        Object object = UnsafeUtil.getObject(message, offset);
        Object object2 = UnsafeUtil.getObject(other, offset);
        if (object != null && object2 != null) {
            UnsafeUtil.putObject(message, offset, Internal.mergeMessage(object, object2));
            setOneofPresent(message, numberAt, pos);
        } else if (object2 != null) {
            UnsafeUtil.putObject(message, offset, object2);
            setOneofPresent(message, numberAt, pos);
        }
    }

    @Override // com.google.protobuf.Schema
    public int getSerializedSize(T message) {
        return this.proto3 ? getSerializedSizeProto3(message) : getSerializedSizeProto2(message);
    }

    private int getSerializedSizeProto2(T message) {
        int i;
        int i2;
        Unsafe unsafe = UNSAFE;
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < this.buffer.length; i6 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i6);
            int numberAt = numberAt(i6);
            int type = type(typeAndOffsetAt);
            if (type > 17) {
                if (this.useCachedSizeField && type >= FieldType.DOUBLE_LIST_PACKED.id() && type <= FieldType.SINT64_LIST_PACKED.id()) {
                    i = this.buffer[i6 + 2] & 1048575;
                    i2 = 0;
                } else {
                    i = 0;
                    i2 = 0;
                }
            } else {
                i = this.buffer[i6 + 2];
                int i7 = 1048575 & i;
                i2 = 1 << (i >>> 20);
                if (i7 != i4) {
                    i5 = unsafe.getInt(message, i7);
                    i4 = i7;
                }
            }
            int i8 = i2;
            long offset = offset(typeAndOffsetAt);
            switch (type) {
                case 0:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeInt64Size(numberAt, unsafe.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeUInt64Size(numberAt, unsafe.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeInt32Size(numberAt, unsafe.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i5 & i8) != 0) {
                        Object object = unsafe.getObject(message, offset);
                        if (object instanceof ByteString) {
                            i3 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) object);
                            break;
                        } else {
                            i3 += CodedOutputStream.computeStringSize(numberAt, (String) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if ((i5 & i8) != 0) {
                        i3 += SchemaUtil.computeSizeMessage(numberAt, unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeUInt32Size(numberAt, unsafe.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeEnumSize(numberAt, unsafe.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeSInt32Size(numberAt, unsafe.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeSInt64Size(numberAt, unsafe.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i5 & i8) != 0) {
                        i3 += CodedOutputStream.computeGroupSize(numberAt, (MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i3 += SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 19:
                    i3 += SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 20:
                    i3 += SchemaUtil.computeSizeInt64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 21:
                    i3 += SchemaUtil.computeSizeUInt64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 22:
                    i3 += SchemaUtil.computeSizeInt32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 23:
                    i3 += SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 24:
                    i3 += SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 25:
                    i3 += SchemaUtil.computeSizeBoolList(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 26:
                    i3 += SchemaUtil.computeSizeStringList(numberAt, (List) unsafe.getObject(message, offset));
                    break;
                case 27:
                    i3 += SchemaUtil.computeSizeMessageList(numberAt, (List) unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                    break;
                case 28:
                    i3 += SchemaUtil.computeSizeByteStringList(numberAt, (List) unsafe.getObject(message, offset));
                    break;
                case 29:
                    i3 += SchemaUtil.computeSizeUInt32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 30:
                    i3 += SchemaUtil.computeSizeEnumList(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 31:
                    i3 += SchemaUtil.computeSizeFixed32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 32:
                    i3 += SchemaUtil.computeSizeFixed64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 33:
                    i3 += SchemaUtil.computeSizeSInt32List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 34:
                    i3 += SchemaUtil.computeSizeSInt64List(numberAt, (List) unsafe.getObject(message, offset), false);
                    break;
                case 35:
                    int computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag) + computeSizeFixed64ListNoTag;
                        break;
                    }
                case 36:
                    int computeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag) + computeSizeFixed32ListNoTag;
                        break;
                    }
                case 37:
                    int computeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeInt64ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeInt64ListNoTag) + computeSizeInt64ListNoTag;
                        break;
                    }
                case 38:
                    int computeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeUInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeUInt64ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeUInt64ListNoTag) + computeSizeUInt64ListNoTag;
                        break;
                    }
                case 39:
                    int computeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeInt32ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeInt32ListNoTag) + computeSizeInt32ListNoTag;
                        break;
                    }
                case 40:
                    int computeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag2);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag2) + computeSizeFixed64ListNoTag2;
                        break;
                    }
                case 41:
                    int computeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag2);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag2) + computeSizeFixed32ListNoTag2;
                        break;
                    }
                case 42:
                    int computeSizeBoolListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeBoolListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeBoolListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeBoolListNoTag) + computeSizeBoolListNoTag;
                        break;
                    }
                case 43:
                    int computeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeUInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeUInt32ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeUInt32ListNoTag) + computeSizeUInt32ListNoTag;
                        break;
                    }
                case 44:
                    int computeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeEnumListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeEnumListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeEnumListNoTag) + computeSizeEnumListNoTag;
                        break;
                    }
                case 45:
                    int computeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag3);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag3) + computeSizeFixed32ListNoTag3;
                        break;
                    }
                case 46:
                    int computeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag3);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag3) + computeSizeFixed64ListNoTag3;
                        break;
                    }
                case 47:
                    int computeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeSInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeSInt32ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeSInt32ListNoTag) + computeSizeSInt32ListNoTag;
                        break;
                    }
                case 48:
                    int computeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeSInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeSInt64ListNoTag);
                        }
                        i3 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeSInt64ListNoTag) + computeSizeSInt64ListNoTag;
                        break;
                    }
                case 49:
                    i3 += SchemaUtil.computeSizeGroupList(numberAt, (List) unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                    break;
                case 50:
                    i3 += this.mapFieldSchema.getSerializedSize(numberAt, unsafe.getObject(message, offset), getMapFieldDefaultEntry(i6));
                    break;
                case 51:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, numberAt, i6)) {
                        Object object2 = unsafe.getObject(message, offset);
                        if (object2 instanceof ByteString) {
                            i3 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) object2);
                            break;
                        } else {
                            i3 += CodedOutputStream.computeStringSize(numberAt, (String) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += SchemaUtil.computeSizeMessage(numberAt, unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) unsafe.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, numberAt, i6)) {
                        i3 += CodedOutputStream.computeGroupSize(numberAt, (MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i6));
                        break;
                    } else {
                        break;
                    }
            }
        }
        int unknownFieldsSerializedSize = i3 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
        if (this.hasExtensions) {
            return unknownFieldsSerializedSize + this.extensionSchema.getExtensions(message).getSerializedSize();
        }
        return unknownFieldsSerializedSize;
    }

    private int getSerializedSizeProto3(T message) {
        int i;
        Unsafe unsafe = UNSAFE;
        int i2 = 0;
        for (int i3 = 0; i3 < this.buffer.length; i3 += 3) {
            int typeAndOffsetAt = typeAndOffsetAt(i3);
            int type = type(typeAndOffsetAt);
            int numberAt = numberAt(i3);
            long offset = offset(typeAndOffsetAt);
            if (type >= FieldType.DOUBLE_LIST_PACKED.id() && type <= FieldType.SINT64_LIST_PACKED.id()) {
                i = this.buffer[i3 + 2] & 1048575;
            } else {
                i = 0;
            }
            switch (type) {
                case 0:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeInt64Size(numberAt, UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeUInt64Size(numberAt, UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeInt32Size(numberAt, UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (isFieldPresent(message, i3)) {
                        Object object = UnsafeUtil.getObject(message, offset);
                        if (object instanceof ByteString) {
                            i2 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) object);
                            break;
                        } else {
                            i2 += CodedOutputStream.computeStringSize(numberAt, (String) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (isFieldPresent(message, i3)) {
                        i2 += SchemaUtil.computeSizeMessage(numberAt, UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeUInt32Size(numberAt, UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeEnumSize(numberAt, UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeSInt32Size(numberAt, UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeSInt64Size(numberAt, UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (isFieldPresent(message, i3)) {
                        i2 += CodedOutputStream.computeGroupSize(numberAt, (MessageLite) UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 += SchemaUtil.computeSizeFixed64List(numberAt, listAt(message, offset), false);
                    break;
                case 19:
                    i2 += SchemaUtil.computeSizeFixed32List(numberAt, listAt(message, offset), false);
                    break;
                case 20:
                    i2 += SchemaUtil.computeSizeInt64List(numberAt, listAt(message, offset), false);
                    break;
                case 21:
                    i2 += SchemaUtil.computeSizeUInt64List(numberAt, listAt(message, offset), false);
                    break;
                case 22:
                    i2 += SchemaUtil.computeSizeInt32List(numberAt, listAt(message, offset), false);
                    break;
                case 23:
                    i2 += SchemaUtil.computeSizeFixed64List(numberAt, listAt(message, offset), false);
                    break;
                case 24:
                    i2 += SchemaUtil.computeSizeFixed32List(numberAt, listAt(message, offset), false);
                    break;
                case 25:
                    i2 += SchemaUtil.computeSizeBoolList(numberAt, listAt(message, offset), false);
                    break;
                case 26:
                    i2 += SchemaUtil.computeSizeStringList(numberAt, listAt(message, offset));
                    break;
                case 27:
                    i2 += SchemaUtil.computeSizeMessageList(numberAt, listAt(message, offset), getMessageFieldSchema(i3));
                    break;
                case 28:
                    i2 += SchemaUtil.computeSizeByteStringList(numberAt, listAt(message, offset));
                    break;
                case 29:
                    i2 += SchemaUtil.computeSizeUInt32List(numberAt, listAt(message, offset), false);
                    break;
                case 30:
                    i2 += SchemaUtil.computeSizeEnumList(numberAt, listAt(message, offset), false);
                    break;
                case 31:
                    i2 += SchemaUtil.computeSizeFixed32List(numberAt, listAt(message, offset), false);
                    break;
                case 32:
                    i2 += SchemaUtil.computeSizeFixed64List(numberAt, listAt(message, offset), false);
                    break;
                case 33:
                    i2 += SchemaUtil.computeSizeSInt32List(numberAt, listAt(message, offset), false);
                    break;
                case 34:
                    i2 += SchemaUtil.computeSizeSInt64List(numberAt, listAt(message, offset), false);
                    break;
                case 35:
                    int computeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag) + computeSizeFixed64ListNoTag;
                        break;
                    }
                case 36:
                    int computeSizeFixed32ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag) + computeSizeFixed32ListNoTag;
                        break;
                    }
                case 37:
                    int computeSizeInt64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeInt64ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeInt64ListNoTag) + computeSizeInt64ListNoTag;
                        break;
                    }
                case 38:
                    int computeSizeUInt64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeUInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeUInt64ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeUInt64ListNoTag) + computeSizeUInt64ListNoTag;
                        break;
                    }
                case 39:
                    int computeSizeInt32ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeInt32ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeInt32ListNoTag) + computeSizeInt32ListNoTag;
                        break;
                    }
                case 40:
                    int computeSizeFixed64ListNoTag2 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag2);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag2) + computeSizeFixed64ListNoTag2;
                        break;
                    }
                case 41:
                    int computeSizeFixed32ListNoTag2 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag2);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag2) + computeSizeFixed32ListNoTag2;
                        break;
                    }
                case 42:
                    int computeSizeBoolListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeBoolListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeBoolListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeBoolListNoTag) + computeSizeBoolListNoTag;
                        break;
                    }
                case 43:
                    int computeSizeUInt32ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeUInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeUInt32ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeUInt32ListNoTag) + computeSizeUInt32ListNoTag;
                        break;
                    }
                case 44:
                    int computeSizeEnumListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeEnumListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeEnumListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeEnumListNoTag) + computeSizeEnumListNoTag;
                        break;
                    }
                case 45:
                    int computeSizeFixed32ListNoTag3 = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed32ListNoTag3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed32ListNoTag3);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed32ListNoTag3) + computeSizeFixed32ListNoTag3;
                        break;
                    }
                case 46:
                    int computeSizeFixed64ListNoTag3 = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeFixed64ListNoTag3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeFixed64ListNoTag3);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeFixed64ListNoTag3) + computeSizeFixed64ListNoTag3;
                        break;
                    }
                case 47:
                    int computeSizeSInt32ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeSInt32ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeSInt32ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeSInt32ListNoTag) + computeSizeSInt32ListNoTag;
                        break;
                    }
                case 48:
                    int computeSizeSInt64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(message, offset));
                    if (computeSizeSInt64ListNoTag <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, i, computeSizeSInt64ListNoTag);
                        }
                        i2 += CodedOutputStream.computeTagSize(numberAt) + CodedOutputStream.computeUInt32SizeNoTag(computeSizeSInt64ListNoTag) + computeSizeSInt64ListNoTag;
                        break;
                    }
                case 49:
                    i2 += SchemaUtil.computeSizeGroupList(numberAt, listAt(message, offset), getMessageFieldSchema(i3));
                    break;
                case 50:
                    i2 += this.mapFieldSchema.getSerializedSize(numberAt, UnsafeUtil.getObject(message, offset), getMapFieldDefaultEntry(i3));
                    break;
                case 51:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeDoubleSize(numberAt, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeFloatSize(numberAt, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeUInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeBoolSize(numberAt, true);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, numberAt, i3)) {
                        Object object2 = UnsafeUtil.getObject(message, offset);
                        if (object2 instanceof ByteString) {
                            i2 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) object2);
                            break;
                        } else {
                            i2 += CodedOutputStream.computeStringSize(numberAt, (String) object2);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += SchemaUtil.computeSizeMessage(numberAt, UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeBytesSize(numberAt, (ByteString) UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeUInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeEnumSize(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeSFixed32Size(numberAt, 0);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeSFixed64Size(numberAt, 0L);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeSInt32Size(numberAt, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeSInt64Size(numberAt, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, numberAt, i3)) {
                        i2 += CodedOutputStream.computeGroupSize(numberAt, (MessageLite) UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i3));
                        break;
                    } else {
                        break;
                    }
            }
        }
        return i2 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> schema, T message) {
        return schema.getSerializedSize(schema.getFromMessage(message));
    }

    private static List listAt(Object message, long offset) {
        return (List) UnsafeUtil.getObject(message, offset);
    }

    @Override // com.google.protobuf.Schema
    public void writeTo(T message, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(message, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(message, writer);
        } else {
            writeFieldsInAscendingOrderProto2(message, writer);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0596  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInAscendingOrderProto2(T r18, com.google.protobuf.Writer r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.writeFieldsInAscendingOrderProto2(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInAscendingOrderProto3(T r13, com.google.protobuf.Writer r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.writeFieldsInAscendingOrderProto3(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFieldsInDescendingOrder(T r11, com.google.protobuf.Writer r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.writeFieldsInDescendingOrder(java.lang.Object, com.google.protobuf.Writer):void");
    }

    private <K, V> void writeMapHelper(Writer writer, int number, Object mapField, int pos) throws IOException {
        if (mapField != null) {
            writer.writeMap(number, (MapEntryLite.Metadata) this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos)), this.mapFieldSchema.forMapData(mapField));
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> schema, T message, Writer writer) throws IOException {
        schema.writeTo(schema.getFromMessage(message), writer);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, Reader reader, ExtensionRegistryLite extensionRegistry) throws IOException {
        if (extensionRegistry == null) {
            throw null;
        }
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, message, reader, extensionRegistry);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
        r1 = r16.checkInitializedCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
        if (r1 >= r16.repeatedFieldOffsetStart) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
        r14 = filterMapUnknownEnumValues(r19, r16.intArray[r1], r14, r17);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
        if (r14 == null) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
        r17.setBuilderToMessage(r19, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private <UT, UB, ET extends com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.UnknownFieldSchema<UT, UB> r17, com.google.protobuf.ExtensionSchema<ET> r18, T r19, com.google.protobuf.Reader r20, com.google.protobuf.ExtensionRegistryLite r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.mergeFromHelper(com.google.protobuf.UnknownFieldSchema, com.google.protobuf.ExtensionSchema, java.lang.Object, com.google.protobuf.Reader, com.google.protobuf.ExtensionRegistryLite):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UnknownFieldSetLite getMutableUnknownFields(Object message) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) message;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
            UnknownFieldSetLite newInstance = UnknownFieldSetLite.newInstance();
            generatedMessageLite.unknownFields = newInstance;
            return newInstance;
        }
        return unknownFieldSetLite;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.protobuf.MessageSchema$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
        }
    }

    private int decodeMapEntryValue(byte[] data, int position, int limit, WireFormat.FieldType fieldType, Class<?> messageType, ArrayDecoders.Registers registers) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int decodeVarint64 = ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return decodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(data, position, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(data, position));
                return position + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(data, position));
                return position + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(data, position));
                return position + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(data, position));
                return position + 4;
            case 9:
            case 10:
            case 11:
                int decodeVarint32 = ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return decodeVarint32;
            case 12:
            case 13:
                int decodeVarint642 = ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return decodeVarint642;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) messageType), data, position, limit, registers);
            case 15:
                int decodeVarint322 = ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return decodeVarint322;
            case 16:
                int decodeVarint643 = ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return decodeVarint643;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.Map, java.util.Map<K, V>] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    private <K, V> int decodeMapEntry(byte[] data, int position, int limit, MapEntryLite.Metadata<K, V> metadata, Map<K, V> target, ArrayDecoders.Registers registers) throws IOException {
        int i;
        int decodeVarint32 = ArrayDecoders.decodeVarint32(data, position, registers);
        int i2 = registers.int1;
        if (i2 < 0 || i2 > limit - decodeVarint32) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i3 = decodeVarint32 + i2;
        K k = metadata.defaultKey;
        V v = metadata.defaultValue;
        while (decodeVarint32 < i3) {
            int i4 = decodeVarint32 + 1;
            byte b = data[decodeVarint32];
            if (b >= 0) {
                i = i4;
            } else {
                i = ArrayDecoders.decodeVarint32(b, data, i4, registers);
                b = (byte) registers.int1;
            }
            int i5 = b >>> 3;
            int i6 = b & 7;
            if (i5 == 1) {
                if (i6 == metadata.keyType.getWireType()) {
                    decodeVarint32 = decodeMapEntryValue(data, i, limit, metadata.keyType, null, registers);
                    k = (K) registers.object1;
                } else {
                    decodeVarint32 = ArrayDecoders.skipField(b, data, i, limit, registers);
                }
            } else {
                if (i5 == 2 && i6 == metadata.valueType.getWireType()) {
                    decodeVarint32 = decodeMapEntryValue(data, i, limit, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    v = (V) registers.object1;
                }
                decodeVarint32 = ArrayDecoders.skipField(b, data, i, limit, registers);
            }
        }
        if (decodeVarint32 != i3) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        target.put(k, v);
        return i3;
    }

    private int parseRepeatedField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, ArrayDecoders.Registers registers) throws IOException {
        int decodeVarint32List = 0;
        Internal.ProtobufList protobufList = (Internal.ProtobufList) UNSAFE.getObject(message, fieldOffset);
        if (!protobufList.isModifiable()) {
            int size = protobufList.size();
            protobufList = protobufList.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            UNSAFE.putObject(message, fieldOffset, protobufList);
        }
        switch (fieldType) {
            case 18:
            case 35:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedDoubleList(data, position, protobufList, registers);
                }
                if (wireType == 1) {
                    return ArrayDecoders.decodeDoubleList(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 19:
            case 36:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedFloatList(data, position, protobufList, registers);
                }
                if (wireType == 5) {
                    return ArrayDecoders.decodeFloatList(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedVarint64List(data, position, protobufList, registers);
                }
                if (wireType == 0) {
                    return ArrayDecoders.decodeVarint64List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedVarint32List(data, position, protobufList, registers);
                }
                if (wireType == 0) {
                    return ArrayDecoders.decodeVarint32List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedFixed64List(data, position, protobufList, registers);
                }
                if (wireType == 1) {
                    return ArrayDecoders.decodeFixed64List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedFixed32List(data, position, protobufList, registers);
                }
                if (wireType == 5) {
                    return ArrayDecoders.decodeFixed32List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 25:
            case 42:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedBoolList(data, position, protobufList, registers);
                }
                if (wireType == 0) {
                    return ArrayDecoders.decodeBoolList(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 26:
                if (wireType == 2) {
                    if ((typeAndOffset & 536870912) == 0) {
                        return ArrayDecoders.decodeStringList(tag, data, position, limit, protobufList, registers);
                    }
                    return ArrayDecoders.decodeStringListRequireUtf8(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 27:
                if (wireType == 2) {
                    return ArrayDecoders.decodeMessageList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, protobufList, registers);
                }
                break;
            case 28:
                if (wireType == 2) {
                    return ArrayDecoders.decodeBytesList(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 30:
            case 44:
                if (wireType == 2) {
                    decodeVarint32List = ArrayDecoders.decodePackedVarint32List(data, position, protobufList, registers);
                } else if (wireType == 0) {
                    decodeVarint32List = ArrayDecoders.decodeVarint32List(tag, data, position, limit, protobufList, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) message;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.filterUnknownEnumList(number, (List<Integer>) protobufList, getEnumFieldVerifier(bufferPosition), unknownFieldSetLite, (UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return decodeVarint32List;
            case 33:
            case 47:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedSInt32List(data, position, protobufList, registers);
                }
                if (wireType == 0) {
                    return ArrayDecoders.decodeSInt32List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 34:
            case 48:
                if (wireType == 2) {
                    return ArrayDecoders.decodePackedSInt64List(data, position, protobufList, registers);
                }
                if (wireType == 0) {
                    return ArrayDecoders.decodeSInt64List(tag, data, position, limit, protobufList, registers);
                }
                break;
            case 49:
                if (wireType == 3) {
                    return ArrayDecoders.decodeGroupList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, protobufList, registers);
                }
                break;
        }
        return position;
    }

    private <K, V> int parseMapField(T message, byte[] data, int position, int limit, int bufferPosition, long fieldOffset, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(bufferPosition);
        Object object = unsafe.getObject(message, fieldOffset);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            unsafe.putObject(message, fieldOffset, newMapField);
            object = newMapField;
        }
        return decodeMapEntry(data, position, limit, (MapEntryLite.Metadata) this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), (Map) this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, ArrayDecoders.Registers registers) throws IOException {
        Object obj;
        Object obj2;
        Unsafe unsafe = UNSAFE;
        long j = this.buffer[bufferPosition + 2] & 1048575;
        switch (fieldType) {
            case 51:
                if (wireType == 1) {
                    unsafe.putObject(message, fieldOffset, Double.valueOf(ArrayDecoders.decodeDouble(data, position)));
                    int i = position + 8;
                    unsafe.putInt(message, j, number);
                    return i;
                }
                break;
            case 52:
                if (wireType == 5) {
                    unsafe.putObject(message, fieldOffset, Float.valueOf(ArrayDecoders.decodeFloat(data, position)));
                    int i2 = position + 4;
                    unsafe.putInt(message, j, number);
                    return i2;
                }
                break;
            case 53:
            case 54:
                if (wireType == 0) {
                    int decodeVarint64 = ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, Long.valueOf(registers.long1));
                    unsafe.putInt(message, j, number);
                    return decodeVarint64;
                }
                break;
            case 55:
            case 62:
                if (wireType == 0) {
                    int decodeVarint32 = ArrayDecoders.decodeVarint32(data, position, registers);
                    unsafe.putObject(message, fieldOffset, Integer.valueOf(registers.int1));
                    unsafe.putInt(message, j, number);
                    return decodeVarint32;
                }
                break;
            case 56:
            case 65:
                if (wireType == 1) {
                    unsafe.putObject(message, fieldOffset, Long.valueOf(ArrayDecoders.decodeFixed64(data, position)));
                    int i3 = position + 8;
                    unsafe.putInt(message, j, number);
                    return i3;
                }
                break;
            case 57:
            case 64:
                if (wireType == 5) {
                    unsafe.putObject(message, fieldOffset, Integer.valueOf(ArrayDecoders.decodeFixed32(data, position)));
                    int i4 = position + 4;
                    unsafe.putInt(message, j, number);
                    return i4;
                }
                break;
            case 58:
                if (wireType == 0) {
                    int decodeVarint642 = ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, Boolean.valueOf(registers.long1 != 0));
                    unsafe.putInt(message, j, number);
                    return decodeVarint642;
                }
                break;
            case 59:
                if (wireType == 2) {
                    int decodeVarint322 = ArrayDecoders.decodeVarint32(data, position, registers);
                    int i5 = registers.int1;
                    if (i5 == 0) {
                        unsafe.putObject(message, fieldOffset, "");
                    } else if ((typeAndOffset & 536870912) != 0 && !Utf8.isValidUtf8(data, decodeVarint322, decodeVarint322 + i5)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    } else {
                        unsafe.putObject(message, fieldOffset, new String(data, decodeVarint322, i5, Internal.UTF_8));
                        decodeVarint322 += i5;
                    }
                    unsafe.putInt(message, j, number);
                    return decodeVarint322;
                }
                break;
            case 60:
                if (wireType == 2) {
                    int decodeMessageField = ArrayDecoders.decodeMessageField(getMessageFieldSchema(bufferPosition), data, position, limit, registers);
                    if (unsafe.getInt(message, j) == number) {
                        obj = unsafe.getObject(message, fieldOffset);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        unsafe.putObject(message, fieldOffset, registers.object1);
                    } else {
                        unsafe.putObject(message, fieldOffset, Internal.mergeMessage(obj, registers.object1));
                    }
                    unsafe.putInt(message, j, number);
                    return decodeMessageField;
                }
                break;
            case 61:
                if (wireType == 2) {
                    int decodeBytes = ArrayDecoders.decodeBytes(data, position, registers);
                    unsafe.putObject(message, fieldOffset, registers.object1);
                    unsafe.putInt(message, j, number);
                    return decodeBytes;
                }
                break;
            case 63:
                if (wireType == 0) {
                    int decodeVarint323 = ArrayDecoders.decodeVarint32(data, position, registers);
                    int i6 = registers.int1;
                    Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(bufferPosition);
                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i6)) {
                        unsafe.putObject(message, fieldOffset, Integer.valueOf(i6));
                        unsafe.putInt(message, j, number);
                    } else {
                        getMutableUnknownFields(message).storeField(tag, Long.valueOf(i6));
                    }
                    return decodeVarint323;
                }
                break;
            case 66:
                if (wireType == 0) {
                    int decodeVarint324 = ArrayDecoders.decodeVarint32(data, position, registers);
                    unsafe.putObject(message, fieldOffset, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                    unsafe.putInt(message, j, number);
                    return decodeVarint324;
                }
                break;
            case 67:
                if (wireType == 0) {
                    int decodeVarint643 = ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                    unsafe.putInt(message, j, number);
                    return decodeVarint643;
                }
                break;
            case 68:
                if (wireType == 3) {
                    int decodeGroupField = ArrayDecoders.decodeGroupField(getMessageFieldSchema(bufferPosition), data, position, limit, (tag & (-8)) | 4, registers);
                    if (unsafe.getInt(message, j) == number) {
                        obj2 = unsafe.getObject(message, fieldOffset);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 == null) {
                        unsafe.putObject(message, fieldOffset, registers.object1);
                    } else {
                        unsafe.putObject(message, fieldOffset, Internal.mergeMessage(obj2, registers.object1));
                    }
                    unsafe.putInt(message, j, number);
                    return decodeGroupField;
                }
                break;
        }
        return position;
    }

    private Schema getMessageFieldSchema(int pos) {
        int i = (pos / 3) * 2;
        Schema schema = (Schema) this.objects[i];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaFor = Protobuf.getInstance().schemaFor((Class) ((Class) this.objects[i + 1]));
        this.objects[i] = schemaFor;
        return schemaFor;
    }

    private Object getMapFieldDefaultEntry(int pos) {
        return this.objects[(pos / 3) * 2];
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int pos) {
        return (Internal.EnumVerifier) this.objects[((pos / 3) * 2) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int parseProto2Message(T message, byte[] data, int position, int limit, int endGroup, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = null;
        int i;
        MessageSchema<T> messageSchema;
        int i2 = 0;
        int i3;
        int i4;
        T t;
        byte b;
        int i5;
        int positionForFieldNumber;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        ArrayDecoders.Registers registers2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        MessageSchema<T> messageSchema2 = this;
        T t2 = message;
        byte[] bArr = data;
        int i16 = limit;
        int i17 = endGroup;
        ArrayDecoders.Registers registers3 = registers;
        Unsafe unsafe2 = UNSAFE;
        int i18 = position;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = -1;
        while (true) {
            if (i18 >= i16) {
                unsafe = unsafe2;
                i = i17;
                messageSchema = messageSchema2;
                i2 = i18;
                i3 = i23;
                i4 = i22;
            } else {
                int i24 = i18 + 1;
                byte b2 = bArr[i18];
                if (b2 >= 0) {
                    b = b2;
                    i5 = i24;
                } else {
                    i5 = ArrayDecoders.decodeVarint32(b2, bArr, i24, registers3);
                    b = (byte) registers3.int1;
                }
                int i25 = b >>> 3;
                int i26 = b & 7;
                if (i25 > i19) {
                    positionForFieldNumber = messageSchema2.positionForFieldNumber(i25, i20 / 3);
                } else {
                    positionForFieldNumber = messageSchema2.positionForFieldNumber(i25);
                }
                if (positionForFieldNumber == -1) {
                    i6 = i25;
                    i2 = i5;
                    i7 = b;
                    i8 = i22;
                    i9 = i23;
                    unsafe = unsafe2;
                    i10 = 0;
                } else {
                    int i27 = messageSchema2.buffer[positionForFieldNumber + 1];
                    int type = type(i27);
                    long offset = offset(i27);
                    int i28 = b;
                    if (type <= 17) {
                        int i29 = messageSchema2.buffer[positionForFieldNumber + 2];
                        int i30 = 1 << (i29 >>> 20);
                        int i31 = i29 & 1048575;
                        if (i31 == i23) {
                            i11 = positionForFieldNumber;
                        } else {
                            if (i23 == -1) {
                                i11 = positionForFieldNumber;
                            } else {
                                i11 = positionForFieldNumber;
                                unsafe2.putInt(t2, i23, i22);
                            }
                            i22 = unsafe2.getInt(t2, i31);
                            i23 = i31;
                        }
                        switch (type) {
                            case 0:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                i14 = i5;
                                if (i26 == 1) {
                                    UnsafeUtil.putDouble(t2, offset, ArrayDecoders.decodeDouble(bArr, i14));
                                    i18 = i14 + 8;
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                } else {
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 1:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                i14 = i5;
                                if (i26 == 5) {
                                    UnsafeUtil.putFloat(t2, offset, ArrayDecoders.decodeFloat(bArr, i14));
                                    i18 = i14 + 4;
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                } else {
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 2:
                            case 3:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                i14 = i5;
                                if (i26 == 0) {
                                    int decodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i14, registers3);
                                    unsafe2.putLong(message, offset, registers3.long1);
                                    i22 |= i30;
                                    i20 = i12;
                                    i18 = decodeVarint64;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                } else {
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 4:
                            case 11:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                i14 = i5;
                                if (i26 == 0) {
                                    i18 = ArrayDecoders.decodeVarint32(bArr, i14, registers3);
                                    unsafe2.putInt(t2, offset, registers3.int1);
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                } else {
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 5:
                            case 14:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 1) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    unsafe2.putLong(message, offset, ArrayDecoders.decodeFixed64(bArr, i5));
                                    i18 = i5 + 8;
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                }
                            case 6:
                            case 13:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 5) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    unsafe2.putInt(t2, offset, ArrayDecoders.decodeFixed32(bArr, i5));
                                    i18 = i5 + 4;
                                    i22 |= i30;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                }
                            case 7:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 0) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    i18 = ArrayDecoders.decodeVarint64(bArr, i5, registers3);
                                    UnsafeUtil.putBoolean(t2, offset, registers3.long1 != 0);
                                    i22 |= i30;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                }
                            case 8:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 2) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    if ((i27 & 536870912) == 0) {
                                        i18 = ArrayDecoders.decodeString(bArr, i5, registers3);
                                    } else {
                                        i18 = ArrayDecoders.decodeStringRequireUtf8(bArr, i5, registers3);
                                    }
                                    unsafe2.putObject(t2, offset, registers3.object1);
                                    i22 |= i30;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                }
                            case 9:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 == 2) {
                                    i18 = ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(i12), bArr, i5, limit, registers3);
                                    if ((i22 & i30) == 0) {
                                        unsafe2.putObject(t2, offset, registers3.object1);
                                    } else {
                                        unsafe2.putObject(t2, offset, Internal.mergeMessage(unsafe2.getObject(t2, offset), registers3.object1));
                                    }
                                    i22 |= i30;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                } else {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 10:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 2) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    i18 = ArrayDecoders.decodeBytes(bArr, i5, registers3);
                                    unsafe2.putObject(t2, offset, registers3.object1);
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                }
                            case 12:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 0) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    i18 = ArrayDecoders.decodeVarint32(bArr, i5, registers3);
                                    int i32 = registers3.int1;
                                    Internal.EnumVerifier enumFieldVerifier = messageSchema2.getEnumFieldVerifier(i12);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i32)) {
                                        unsafe2.putInt(t2, offset, i32);
                                        i22 |= i30;
                                        i17 = endGroup;
                                        i20 = i12;
                                        i21 = i13;
                                        i19 = i6;
                                        i16 = limit;
                                        break;
                                    } else {
                                        getMutableUnknownFields(message).storeField(i13, Long.valueOf(i32));
                                        i17 = endGroup;
                                        i20 = i12;
                                        i21 = i13;
                                        i19 = i6;
                                        i16 = limit;
                                        break;
                                    }
                                }
                                // unreachable: break;
                            case 15:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                bArr = data;
                                if (i26 != 0) {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    i18 = ArrayDecoders.decodeVarint32(bArr, i5, registers3);
                                    unsafe2.putInt(t2, offset, CodedInputStream.decodeZigZag32(registers3.int1));
                                    i22 |= i30;
                                    i17 = endGroup;
                                    i20 = i12;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    break;
                                }
                            case 16:
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                if (i26 == 0) {
                                    bArr = data;
                                    int decodeVarint642 = ArrayDecoders.decodeVarint64(bArr, i5, registers3);
                                    unsafe2.putLong(message, offset, CodedInputStream.decodeZigZag64(registers3.long1));
                                    i22 |= i30;
                                    i20 = i12;
                                    i18 = decodeVarint642;
                                    i21 = i13;
                                    i19 = i6;
                                    i16 = limit;
                                    i17 = endGroup;
                                    break;
                                } else {
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                }
                            case 17:
                                if (i26 != 3) {
                                    i12 = i11;
                                    i13 = i28;
                                    i6 = i25;
                                    i14 = i5;
                                    i8 = i22;
                                    i9 = i23;
                                    i10 = i12;
                                    unsafe = unsafe2;
                                    i2 = i14;
                                    i7 = i13;
                                    break;
                                } else {
                                    int i33 = i11;
                                    i18 = ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(i33), data, i5, limit, (i25 << 3) | 4, registers);
                                    if ((i22 & i30) == 0) {
                                        unsafe2.putObject(t2, offset, registers3.object1);
                                    } else {
                                        unsafe2.putObject(t2, offset, Internal.mergeMessage(unsafe2.getObject(t2, offset), registers3.object1));
                                    }
                                    i22 |= i30;
                                    bArr = data;
                                    i17 = endGroup;
                                    i20 = i33;
                                    i21 = i28;
                                    i19 = i25;
                                    i16 = limit;
                                    break;
                                }
                            default:
                                i14 = i5;
                                i12 = i11;
                                i13 = i28;
                                i6 = i25;
                                i8 = i22;
                                i9 = i23;
                                i10 = i12;
                                unsafe = unsafe2;
                                i2 = i14;
                                i7 = i13;
                                break;
                        }
                    } else {
                        int i34 = positionForFieldNumber;
                        i6 = i25;
                        bArr = data;
                        int i35 = i5;
                        if (type == 27) {
                            if (i26 != 2) {
                                i10 = i34;
                                i8 = i22;
                                i9 = i23;
                                unsafe = unsafe2;
                                i15 = i35;
                                i7 = i28;
                                i2 = i15;
                            } else {
                                Internal.ProtobufList protobufList = (Internal.ProtobufList) unsafe2.getObject(t2, offset);
                                if (!protobufList.isModifiable()) {
                                    int size = protobufList.size();
                                    protobufList = protobufList.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                                    unsafe2.putObject(t2, offset, protobufList);
                                }
                                i18 = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(i34), i28, data, i35, limit, protobufList, registers);
                                i17 = endGroup;
                                i21 = i28;
                                i19 = i6;
                                i20 = i34;
                                i22 = i22;
                                i16 = limit;
                            }
                        } else {
                            i10 = i34;
                            i8 = i22;
                            if (type <= 49) {
                                i9 = i23;
                                unsafe = unsafe2;
                                i7 = i28;
                                i18 = parseRepeatedField(message, data, i35, limit, i28, i6, i26, i10, i27, type, offset, registers);
                                if (i18 != i35) {
                                    messageSchema2 = this;
                                    t2 = message;
                                    bArr = data;
                                    i16 = limit;
                                    i17 = endGroup;
                                    registers3 = registers;
                                    i19 = i6;
                                    i21 = i7;
                                    i23 = i9;
                                    i20 = i10;
                                    i22 = i8;
                                    unsafe2 = unsafe;
                                } else {
                                    i2 = i18;
                                }
                            } else {
                                unsafe = unsafe2;
                                i15 = i35;
                                i7 = i28;
                                i9 = i23;
                                if (type == 50) {
                                    if (i26 == 2) {
                                        i18 = parseMapField(message, data, i15, limit, i10, offset, registers);
                                        if (i18 != i15) {
                                            messageSchema2 = this;
                                            t2 = message;
                                            bArr = data;
                                            i16 = limit;
                                            i17 = endGroup;
                                            registers3 = registers;
                                            i19 = i6;
                                            i21 = i7;
                                            i23 = i9;
                                            i20 = i10;
                                            i22 = i8;
                                            unsafe2 = unsafe;
                                        } else {
                                            i2 = i18;
                                        }
                                    } else {
                                        i2 = i15;
                                    }
                                } else {
                                    i18 = parseOneofField(message, data, i15, limit, i7, i6, i26, i27, type, offset, i10, registers);
                                    if (i18 == i15) {
                                        i2 = i18;
                                    } else {
                                        messageSchema2 = this;
                                        t2 = message;
                                        bArr = data;
                                        i16 = limit;
                                        i17 = endGroup;
                                        registers3 = registers;
                                        i19 = i6;
                                        i21 = i7;
                                        i23 = i9;
                                        i20 = i10;
                                        i22 = i8;
                                        unsafe2 = unsafe;
                                    }
                                }
                            }
                        }
                    }
                }
                int i36 = i7;
                if (i36 == endGroup && endGroup != 0) {
                    messageSchema = this;
                    i = endGroup;
                    i21 = i36;
                    i3 = i9;
                    i4 = i8;
                } else {
                    if (!this.hasExtensions) {
                        registers2 = registers;
                    } else {
                        registers2 = registers;
                        if (registers2.extensionRegistry != ExtensionRegistryLite.getEmptyRegistry()) {
                            i18 = ArrayDecoders.decodeExtensionOrUnknownField(i36, data, i2, limit, message, this.defaultInstance, (UnknownFieldSchema) this.unknownFieldSchema, registers);
                            t2 = message;
                            bArr = data;
                            i16 = limit;
                            i21 = i36;
                            messageSchema2 = this;
                            registers3 = registers2;
                            i19 = i6;
                            i23 = i9;
                            i20 = i10;
                            i22 = i8;
                            i17 = endGroup;
                            unsafe2 = unsafe;
                        }
                    }
                    i18 = ArrayDecoders.decodeUnknownField(i36, data, i2, limit, getMutableUnknownFields(message), registers);
                    t2 = message;
                    bArr = data;
                    i16 = limit;
                    i21 = i36;
                    messageSchema2 = this;
                    registers3 = registers2;
                    i19 = i6;
                    i23 = i9;
                    i20 = i10;
                    i22 = i8;
                    i17 = endGroup;
                    unsafe2 = unsafe;
                }
            }
            if (false) {
                break;
            }
        }
        if (i3 == -1) {
            t = message;
        } else {
            long j = i3;
            t = message;
            unsafe.putInt(t, j, i4);
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i37 = messageSchema.checkInitializedCount; i37 < messageSchema.repeatedFieldOffsetStart; i37++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t, messageSchema.intArray[i37], unknownFieldSetLite, (UnknownFieldSchema) messageSchema.unknownFieldSchema);
        }
        if (unknownFieldSetLite != null) {
            ((UnknownFieldSchema) messageSchema.unknownFieldSchema).setBuilderToMessage(t, unknownFieldSetLite);
        }
        if (i == 0) {
            if (i2 != limit) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (i2 > limit || i21 != i) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    private int parseProto3Message(T message, byte[] data, int position, int limit, ArrayDecoders.Registers registers) throws IOException {
        byte b;
        int i;
        int positionForFieldNumber;
        int i2 = 0;
        int i3 = 0;
        Unsafe unsafe = null;
        int i4 = 0;
        int i5;
        MessageSchema<T> messageSchema = this;
        T t = message;
        byte[] bArr = data;
        int i6 = limit;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int i7 = -1;
        int i8 = position;
        int i9 = -1;
        int i10 = 0;
        while (i8 < i6) {
            int i11 = i8 + 1;
            byte b2 = bArr[i8];
            if (b2 >= 0) {
                b = b2;
                i = i11;
            } else {
                i = ArrayDecoders.decodeVarint32(b2, bArr, i11, registers2);
                b = (byte) registers2.int1;
            }
            int i12 = b >>> 3;
            int i13 = b & 7;
            if (i12 > i9) {
                positionForFieldNumber = messageSchema.positionForFieldNumber(i12, i10 / 3);
            } else {
                positionForFieldNumber = messageSchema.positionForFieldNumber(i12);
            }
            if (positionForFieldNumber == i7) {
                i2 = i12;
                i3 = i;
                unsafe = unsafe2;
                i4 = 0;
            } else {
                int i14 = messageSchema.buffer[positionForFieldNumber + 1];
                int type = type(i14);
                long offset = offset(i14);
                if (type <= 17) {
                    switch (type) {
                        case 0:
                            int i15 = positionForFieldNumber;
                            if (i13 == 1) {
                                UnsafeUtil.putDouble(t, offset, ArrayDecoders.decodeDouble(bArr, i));
                                i8 = i + 8;
                                i9 = i12;
                                i10 = i15;
                                i7 = -1;
                                continue;
                            } else {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i15;
                                i3 = i5;
                                break;
                            }
                        case 1:
                            int i16 = positionForFieldNumber;
                            if (i13 == 5) {
                                UnsafeUtil.putFloat(t, offset, ArrayDecoders.decodeFloat(bArr, i));
                                i8 = i + 4;
                                i9 = i12;
                                i10 = i16;
                                i7 = -1;
                                continue;
                            } else {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i16;
                                i3 = i5;
                                break;
                            }
                        case 2:
                        case 3:
                            int i17 = positionForFieldNumber;
                            if (i13 != 0) {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i17;
                                i3 = i5;
                                break;
                            } else {
                                int decodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i, registers2);
                                unsafe2.putLong(message, offset, registers2.long1);
                                i8 = decodeVarint64;
                                i9 = i12;
                                i10 = i17;
                                i7 = -1;
                                continue;
                            }
                        case 4:
                        case 11:
                            int i18 = positionForFieldNumber;
                            if (i13 != 0) {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i18;
                                i3 = i5;
                                break;
                            } else {
                                i8 = ArrayDecoders.decodeVarint32(bArr, i, registers2);
                                unsafe2.putInt(t, offset, registers2.int1);
                                i9 = i12;
                                i10 = i18;
                                i7 = -1;
                                continue;
                            }
                        case 5:
                        case 14:
                            if (i13 == 1) {
                                unsafe2.putLong(message, offset, ArrayDecoders.decodeFixed64(bArr, i));
                                i8 = i + 8;
                                i9 = i12;
                                i10 = positionForFieldNumber;
                                i7 = -1;
                                continue;
                            } else {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = positionForFieldNumber;
                                i3 = i5;
                                break;
                            }
                        case 6:
                        case 13:
                            if (i13 == 5) {
                                unsafe2.putInt(t, offset, ArrayDecoders.decodeFixed32(bArr, i));
                                i8 = i + 4;
                                i10 = positionForFieldNumber;
                                i9 = i12;
                                i7 = -1;
                                continue;
                            } else {
                                i4 = positionForFieldNumber;
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i3 = i5;
                                break;
                            }
                        case 7:
                            if (i13 != 0) {
                                i4 = positionForFieldNumber;
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i3 = i5;
                                break;
                            } else {
                                int decodeVarint642 = ArrayDecoders.decodeVarint64(bArr, i, registers2);
                                UnsafeUtil.putBoolean(t, offset, registers2.long1 != 0);
                                i8 = decodeVarint642;
                                i10 = positionForFieldNumber;
                                i9 = i12;
                                i7 = -1;
                                continue;
                            }
                        case 8:
                            if (i13 != 2) {
                                i4 = positionForFieldNumber;
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i3 = i5;
                                break;
                            } else {
                                if ((536870912 & i14) == 0) {
                                    i8 = ArrayDecoders.decodeString(bArr, i, registers2);
                                } else {
                                    i8 = ArrayDecoders.decodeStringRequireUtf8(bArr, i, registers2);
                                }
                                unsafe2.putObject(t, offset, registers2.object1);
                                i10 = positionForFieldNumber;
                                i9 = i12;
                                i7 = -1;
                                continue;
                            }
                        case 9:
                            if (i13 != 2) {
                                i4 = positionForFieldNumber;
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i3 = i5;
                                break;
                            } else {
                                i8 = ArrayDecoders.decodeMessageField(messageSchema.getMessageFieldSchema(positionForFieldNumber), bArr, i, i6, registers2);
                                Object object = unsafe2.getObject(t, offset);
                                if (object == null) {
                                    unsafe2.putObject(t, offset, registers2.object1);
                                } else {
                                    unsafe2.putObject(t, offset, Internal.mergeMessage(object, registers2.object1));
                                }
                                i10 = positionForFieldNumber;
                                i9 = i12;
                                i7 = -1;
                                continue;
                            }
                        case 10:
                            if (i13 != 2) {
                                i4 = positionForFieldNumber;
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i3 = i5;
                                break;
                            } else {
                                i8 = ArrayDecoders.decodeBytes(bArr, i, registers2);
                                unsafe2.putObject(t, offset, registers2.object1);
                                i10 = positionForFieldNumber;
                                i9 = i12;
                                i7 = -1;
                                continue;
                            }
                        case 12:
                            int i19 = positionForFieldNumber;
                            if (i13 != 0) {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i19;
                                i3 = i5;
                                break;
                            } else {
                                i8 = ArrayDecoders.decodeVarint32(bArr, i, registers2);
                                unsafe2.putInt(t, offset, registers2.int1);
                                i9 = i12;
                                i10 = i19;
                                i7 = -1;
                                continue;
                            }
                        case 15:
                            int i20 = positionForFieldNumber;
                            if (i13 != 0) {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = i20;
                                i3 = i5;
                                break;
                            } else {
                                i8 = ArrayDecoders.decodeVarint32(bArr, i, registers2);
                                unsafe2.putInt(t, offset, CodedInputStream.decodeZigZag32(registers2.int1));
                                i9 = i12;
                                i10 = i20;
                                i7 = -1;
                                continue;
                            }
                        case 16:
                            if (i13 != 0) {
                                i2 = i12;
                                i5 = i;
                                unsafe = unsafe2;
                                i4 = positionForFieldNumber;
                                i3 = i5;
                                break;
                            } else {
                                int decodeVarint643 = ArrayDecoders.decodeVarint64(bArr, i, registers2);
                                unsafe2.putLong(message, offset, CodedInputStream.decodeZigZag64(registers2.long1));
                                i8 = decodeVarint643;
                                i9 = i12;
                                i10 = positionForFieldNumber;
                                i7 = -1;
                                continue;
                            }
                        default:
                            i2 = i12;
                            i5 = i;
                            unsafe = unsafe2;
                            i4 = positionForFieldNumber;
                            i3 = i5;
                            break;
                    }
                } else if (type == 27) {
                    if (i13 != 2) {
                        i4 = positionForFieldNumber;
                        i2 = i12;
                        i5 = i;
                        unsafe = unsafe2;
                        i3 = i5;
                    } else {
                        Internal.ProtobufList protobufList = (Internal.ProtobufList) unsafe2.getObject(t, offset);
                        if (!protobufList.isModifiable()) {
                            int size = protobufList.size();
                            protobufList = protobufList.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t, offset, protobufList);
                        }
                        i8 = ArrayDecoders.decodeMessageList(messageSchema.getMessageFieldSchema(positionForFieldNumber), b, data, i, limit, protobufList, registers);
                        i9 = i12;
                        i10 = positionForFieldNumber;
                        i7 = -1;
                    }
                } else {
                    i4 = positionForFieldNumber;
                    if (type <= 49) {
                        i2 = i12;
                        int i21 = i;
                        unsafe = unsafe2;
                        i8 = parseRepeatedField(message, data, i, limit, b, i12, i13, i4, i14, type, offset, registers);
                        if (i8 != i21) {
                            i7 = -1;
                            messageSchema = this;
                            t = message;
                            bArr = data;
                            i6 = limit;
                            registers2 = registers;
                            unsafe2 = unsafe;
                            i10 = i4;
                            i9 = i2;
                        } else {
                            i3 = i8;
                        }
                    } else {
                        i2 = i12;
                        i5 = i;
                        unsafe = unsafe2;
                        if (type == 50) {
                            if (i13 == 2) {
                                i8 = parseMapField(message, data, i5, limit, i4, offset, registers);
                                if (i8 != i5) {
                                    i7 = -1;
                                    messageSchema = this;
                                    t = message;
                                    bArr = data;
                                    i6 = limit;
                                    registers2 = registers;
                                    unsafe2 = unsafe;
                                    i10 = i4;
                                    i9 = i2;
                                } else {
                                    i3 = i8;
                                }
                            } else {
                                i3 = i5;
                            }
                        } else {
                            i8 = parseOneofField(message, data, i5, limit, b, i2, i13, i14, type, offset, i4, registers);
                            if (i8 == i5) {
                                i3 = i8;
                            } else {
                                i7 = -1;
                                messageSchema = this;
                                t = message;
                                bArr = data;
                                i6 = limit;
                                registers2 = registers;
                                unsafe2 = unsafe;
                                i10 = i4;
                                i9 = i2;
                            }
                        }
                    }
                }
            }
            i8 = ArrayDecoders.decodeUnknownField(b, data, i3, limit, getMutableUnknownFields(message), registers);
            i7 = -1;
            messageSchema = this;
            t = message;
            bArr = data;
            i6 = limit;
            registers2 = registers;
            unsafe2 = unsafe;
            i10 = i4;
            i9 = i2;
        }
        if (i8 != limit) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i8;
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, byte[] data, int position, int limit, ArrayDecoders.Registers registers) throws IOException {
        if (this.proto3) {
            parseProto3Message(message, data, position, limit, registers);
        } else {
            parseProto2Message(message, data, position, limit, 0, registers);
        }
    }

    @Override // com.google.protobuf.Schema
    public void makeImmutable(T message) {
        int i;
        int i2 = this.checkInitializedCount;
        while (true) {
            i = this.repeatedFieldOffsetStart;
            if (i2 >= i) {
                break;
            }
            long offset = offset(typeAndOffsetAt(this.intArray[i2]));
            Object object = UnsafeUtil.getObject(message, offset);
            if (object != null) {
                UnsafeUtil.putObject(message, offset, this.mapFieldSchema.toImmutable(object));
            }
            i2++;
        }
        int length = this.intArray.length;
        while (i < length) {
            this.listFieldSchema.makeImmutableListAt(message, this.intArray[i]);
            i++;
        }
        this.unknownFieldSchema.makeImmutable(message);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(message);
        }
    }

    private final <K, V> void mergeMap(Object message, int pos, Object mapDefaultEntry, ExtensionRegistryLite extensionRegistry, Reader reader) throws IOException {
        long offset = offset(typeAndOffsetAt(pos));
        Object object = UnsafeUtil.getObject(message, offset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(mapDefaultEntry);
            UnsafeUtil.putObject(message, offset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object newMapField = this.mapFieldSchema.newMapField(mapDefaultEntry);
            this.mapFieldSchema.mergeFrom(newMapField, object);
            UnsafeUtil.putObject(message, offset, newMapField);
            object = newMapField;
        }
        reader.readMap((Map) this.mapFieldSchema.forMutableMapData(object), (MapEntryLite.Metadata) this.mapFieldSchema.forMapMetadata(mapDefaultEntry), extensionRegistry);
    }

    private final <UT, UB> UB filterMapUnknownEnumValues(Object message, int pos, UB unknownFields, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        int numberAt = numberAt(pos);
        Object object = UnsafeUtil.getObject(message, offset(typeAndOffsetAt(pos)));
        if (object == null) {
            return unknownFields;
        }
        Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(pos);
        if (enumFieldVerifier == null) {
            return unknownFields;
        }
        return (UB) filterUnknownEnumMap(pos, numberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, unknownFields, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int pos, int number, Map<K, V> mapData, Internal.EnumVerifier enumVerifier, UB unknownFields, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> forMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos));
        Iterator<Map.Entry<K, V>> it = mapData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (unknownFields == null) {
                    unknownFields = unknownFieldSchema.newBuilder();
                }
                ByteString.CodedBuilder newCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize((MapEntryLite.Metadata) forMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(newCodedBuilder.getCodedOutput(), (MapEntryLite.Metadata) forMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(unknownFields, number, newCodedBuilder.build());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return unknownFields;
    }

    @Override // com.google.protobuf.Schema
    public final boolean isInitialized(T message) {
        int i;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < this.checkInitializedCount; i4++) {
            int i5 = this.intArray[i4];
            int numberAt = numberAt(i5);
            int typeAndOffsetAt = typeAndOffsetAt(i5);
            if (this.proto3) {
                i = 0;
            } else {
                int i6 = this.buffer[i5 + 2];
                int i7 = 1048575 & i6;
                i = 1 << (i6 >>> 20);
                if (i7 != i2) {
                    i3 = UNSAFE.getInt(message, i7);
                    i2 = i7;
                }
            }
            if (isRequired(typeAndOffsetAt) && !isFieldPresent(message, i5, i3, i)) {
                return false;
            }
            int type = type(typeAndOffsetAt);
            if (type == 9 || type == 17) {
                if (isFieldPresent(message, i5, i3, i) && !isInitialized(message, typeAndOffsetAt, getMessageFieldSchema(i5))) {
                    return false;
                }
            } else {
                if (type != 27) {
                    if (type == 60 || type == 68) {
                        if (isOneofPresent(message, numberAt, i5) && !isInitialized(message, typeAndOffsetAt, getMessageFieldSchema(i5))) {
                            return false;
                        }
                    } else if (type != 49) {
                        if (type == 50 && !isMapInitialized(message, typeAndOffsetAt, i5)) {
                            return false;
                        }
                    }
                }
                if (!isListInitialized(message, typeAndOffsetAt, i5)) {
                    return false;
                }
            }
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(message).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object message, int typeAndOffset, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(message, offset(typeAndOffset)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object message, int typeAndOffset, int pos) {
        List list = (List) UnsafeUtil.getObject(message, offset(typeAndOffset));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(pos);
        for (int i = 0; i < list.size(); i++) {
            if (!messageFieldSchema.isInitialized(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.Schema] */
    private boolean isMapInitialized(T message, int typeAndOffset, int pos) {
        Map<?, ?> forMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(message, offset(typeAndOffset)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        Schema<T> schema = null;
        for (Object obj : forMapData.values()) {
            if (schema == null) {
                schema = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            boolean isInitialized = ((Schema) schema).isInitialized(obj);
            schema = schema;
            if (!isInitialized) {
                return false;
            }
        }
        return true;
    }

    private void writeString(int fieldNumber, Object value, Writer writer) throws IOException {
        if (value instanceof String) {
            writer.writeString(fieldNumber, (String) value);
        } else {
            writer.writeBytes(fieldNumber, (ByteString) value);
        }
    }

    private void readString(Object message, int typeAndOffset, Reader reader) throws IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readString());
        } else {
            UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
        }
    }

    private void readStringList(Object message, int typeAndOffset, Reader reader) throws IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        }
    }

    private <E> void readMessageList(Object message, int typeAndOffset, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistry) throws IOException {
        reader.readMessageList(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)), schema, extensionRegistry);
    }

    private <E> void readGroupList(Object message, long offset, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistry) throws IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private int numberAt(int pos) {
        return this.buffer[pos];
    }

    private int typeAndOffsetAt(int pos) {
        return this.buffer[pos + 1];
    }

    private int presenceMaskAndOffsetAt(int pos) {
        return this.buffer[pos + 2];
    }

    private static int type(int value) {
        return (value & 267386880) >>> 20;
    }

    private static boolean isRequired(int value) {
        return (value & 268435456) != 0;
    }

    private static boolean isEnforceUtf8(int value) {
        return (value & 536870912) != 0;
    }

    private static long offset(int value) {
        return value & 1048575;
    }

    private static <T> double doubleAt(T message, long offset) {
        return UnsafeUtil.getDouble(message, offset);
    }

    private static <T> float floatAt(T message, long offset) {
        return UnsafeUtil.getFloat(message, offset);
    }

    private static <T> int intAt(T message, long offset) {
        return UnsafeUtil.getInt(message, offset);
    }

    private static <T> long longAt(T message, long offset) {
        return UnsafeUtil.getLong(message, offset);
    }

    private static <T> boolean booleanAt(T message, long offset) {
        return UnsafeUtil.getBoolean(message, offset);
    }

    private static <T> double oneofDoubleAt(T message, long offset) {
        return ((Double) UnsafeUtil.getObject(message, offset)).doubleValue();
    }

    private static <T> float oneofFloatAt(T message, long offset) {
        return ((Float) UnsafeUtil.getObject(message, offset)).floatValue();
    }

    private static <T> int oneofIntAt(T message, long offset) {
        return ((Integer) UnsafeUtil.getObject(message, offset)).intValue();
    }

    private static <T> long oneofLongAt(T message, long offset) {
        return ((Long) UnsafeUtil.getObject(message, offset)).longValue();
    }

    private static <T> boolean oneofBooleanAt(T message, long offset) {
        return ((Boolean) UnsafeUtil.getObject(message, offset)).booleanValue();
    }

    private boolean arePresentForEquals(T message, T other, int pos) {
        return isFieldPresent(message, pos) == isFieldPresent(other, pos);
    }

    private boolean isFieldPresent(T message, int pos, int presenceField, int presenceMask) {
        if (this.proto3) {
            return isFieldPresent(message, pos);
        }
        return (presenceField & presenceMask) != 0;
    }

    private boolean isFieldPresent(T message, int pos) {
        if (this.proto3) {
            int typeAndOffsetAt = typeAndOffsetAt(pos);
            long offset = offset(typeAndOffsetAt);
            switch (type(typeAndOffsetAt)) {
                case 0:
                    return UnsafeUtil.getDouble(message, offset) != 0.0d;
                case 1:
                    return UnsafeUtil.getFloat(message, offset) != 0.0f;
                case 2:
                    return UnsafeUtil.getLong(message, offset) != 0;
                case 3:
                    return UnsafeUtil.getLong(message, offset) != 0;
                case 4:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 5:
                    return UnsafeUtil.getLong(message, offset) != 0;
                case 6:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 7:
                    return UnsafeUtil.getBoolean(message, offset);
                case 8:
                    Object object = UnsafeUtil.getObject(message, offset);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString) {
                        return !ByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return UnsafeUtil.getObject(message, offset) != null;
                case 10:
                    return !ByteString.EMPTY.equals(UnsafeUtil.getObject(message, offset));
                case 11:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 12:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 13:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 14:
                    return UnsafeUtil.getLong(message, offset) != 0;
                case 15:
                    return UnsafeUtil.getInt(message, offset) != 0;
                case 16:
                    return UnsafeUtil.getLong(message, offset) != 0;
                case 17:
                    return UnsafeUtil.getObject(message, offset) != null;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos);
        return (UnsafeUtil.getInt(message, (long) (presenceMaskAndOffsetAt & 1048575)) & (1 << (presenceMaskAndOffsetAt >>> 20))) != 0;
    }

    private void setFieldPresent(T message, int pos) {
        if (this.proto3) {
            return;
        }
        int presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos);
        long j = presenceMaskAndOffsetAt & 1048575;
        UnsafeUtil.putInt(message, j, UnsafeUtil.getInt(message, j) | (1 << (presenceMaskAndOffsetAt >>> 20)));
    }

    private boolean isOneofPresent(T message, int fieldNumber, int pos) {
        return UnsafeUtil.getInt(message, (long) (presenceMaskAndOffsetAt(pos) & 1048575)) == fieldNumber;
    }

    private boolean isOneofCaseEqual(T message, T other, int pos) {
        long presenceMaskAndOffsetAt = presenceMaskAndOffsetAt(pos) & 1048575;
        return UnsafeUtil.getInt(message, presenceMaskAndOffsetAt) == UnsafeUtil.getInt(other, presenceMaskAndOffsetAt);
    }

    private void setOneofPresent(T message, int fieldNumber, int pos) {
        UnsafeUtil.putInt(message, presenceMaskAndOffsetAt(pos) & 1048575, fieldNumber);
    }

    private int positionForFieldNumber(final int number) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, 0);
        }
        return -1;
    }

    private int positionForFieldNumber(final int number, final int min) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, min);
        }
        return -1;
    }

    private int slowPositionForFieldNumber(final int number, int min) {
        int length = (this.buffer.length / 3) - 1;
        while (min <= length) {
            int i = (length + min) >>> 1;
            int i2 = i * 3;
            int numberAt = numberAt(i2);
            if (number == numberAt) {
                return i2;
            }
            if (number < numberAt) {
                length = i - 1;
            } else {
                min = i + 1;
            }
        }
        return -1;
    }
}
