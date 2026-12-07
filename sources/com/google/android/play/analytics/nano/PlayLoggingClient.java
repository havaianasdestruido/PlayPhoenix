package com.google.android.play.analytics.nano;

import android.support.v4.app.FrameMetricsAggregator;
import android.support.v4.app.NotificationCompat;
import com.google.android.play.analytics.nano.Metalog;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.play.logging.proto.OrientationTypeProto;
import com.google.android.play.analytics.nano.PlayLoggingClient;
import com.google.wireless.android.play.playlog.proto.ClientAnalytics;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class PlayLoggingClient {

    /* loaded from: classes2.dex */
    public static final class PlayLogRequest extends ExtendableMessageNano<PlayLogRequest> {
        public java.lang.String adid_;

        public com.google.android.play.analytics.nano.PlayLoggingClient.ClientInfo clientInfo;

        public com.google.android.play.analytics.nano.PlayLoggingClient.DeviceStatus deviceStatus;

        public com.google.android.play.analytics.nano.PlayLoggingClient.PlayLogEvent[] logEvent;

        public java.lang.Integer logSource_;

        public com.google.android.play.analytics.nano.Metalog.PlayMetalog metalog;

        public com.google.protobuf.nano.FieldArray unknownFieldData;


        public int bitField0_;

        public int cachedSize;


        public long clientServerTimeAdjustmentMs_;


        public boolean isLimitAdTrackingEnabled_;




        public long requestTimeMs_;

        public byte[][] serializedLogEvents;





        public PlayLogRequest setLogSource(ClientAnalytics.LogRequest.LogSource value) {
            this.logSource_ = value == null ? null : Integer.valueOf(value.getNumber());
            this.bitField0_ |= 1;
            return this;
        }

        public PlayLogRequest setRequestTimeMs(long value) {
            this.bitField0_ |= 2;
            this.requestTimeMs_ = value;
            return this;
        }

        public PlayLogRequest setClientServerTimeAdjustmentMs(long value) {
            this.bitField0_ |= 4;
            this.clientServerTimeAdjustmentMs_ = value;
            return this;
        }

        public PlayLogRequest setAdid(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 8;
            this.adid_ = value;
            return this;
        }

        public PlayLogRequest setIsLimitAdTrackingEnabled(boolean value) {
            this.bitField0_ |= 16;
            this.isLimitAdTrackingEnabled_ = value;
            return this;
        }

        public PlayLogRequest() {
            clear();
        }

        public PlayLogRequest clear() {
            this.bitField0_ = 0;
            this.clientInfo = null;
            this.logSource_ = ClientAnalytics.LogRequest.LogSource.UNKNOWN == null ? null : Integer.valueOf(ClientAnalytics.LogRequest.LogSource.UNKNOWN.getNumber());
            this.logEvent = PlayLogEvent.emptyArray();
            this.requestTimeMs_ = 0L;
            this.serializedLogEvents = WireFormatNano.EMPTY_BYTES_ARRAY;
            this.deviceStatus = null;
            this.metalog = null;
            this.clientServerTimeAdjustmentMs_ = 0L;
            this.adid_ = "";
            this.isLimitAdTrackingEnabled_ = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlayLogRequest) {
                PlayLogRequest playLogRequest = (PlayLogRequest) o;
                PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
                if (clientInfo == null) {
                    if (playLogRequest.clientInfo != null) {
                        return false;
                    }
                } else if (!clientInfo.equals(playLogRequest.clientInfo)) {
                    return false;
                }
                if ((this.bitField0_ & 1) == (playLogRequest.bitField0_ & 1) && this.logSource_ == playLogRequest.logSource_ && InternalNano.equals(this.logEvent, playLogRequest.logEvent) && (this.bitField0_ & 2) == (playLogRequest.bitField0_ & 2) && this.requestTimeMs_ == playLogRequest.requestTimeMs_ && InternalNano.equals(this.serializedLogEvents, playLogRequest.serializedLogEvents)) {
                    PlayLoggingClient.DeviceStatus deviceStatus = this.deviceStatus;
                    if (deviceStatus == null) {
                        if (playLogRequest.deviceStatus != null) {
                            return false;
                        }
                    } else if (!deviceStatus.equals(playLogRequest.deviceStatus)) {
                        return false;
                    }
                    Metalog.PlayMetalog playMetalog = this.metalog;
                    if (playMetalog == null) {
                        if (playLogRequest.metalog != null) {
                            return false;
                        }
                    } else if (!playMetalog.equals(playLogRequest.metalog)) {
                        return false;
                    }
                    int i = this.bitField0_;
                    int i2 = i & 4;
                    int i3 = playLogRequest.bitField0_;
                    if (i2 == (i3 & 4) && this.clientServerTimeAdjustmentMs_ == playLogRequest.clientServerTimeAdjustmentMs_ && (i & 8) == (i3 & 8) && this.adid_.equals(playLogRequest.adid_) && (this.bitField0_ & 16) == (playLogRequest.bitField0_ & 16) && this.isLimitAdTrackingEnabled_ == playLogRequest.isLimitAdTrackingEnabled_) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return playLogRequest.unknownFieldData == null || playLogRequest.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(playLogRequest.unknownFieldData);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (clientInfo == null ? 0 : clientInfo.hashCode());
            Integer num = this.logSource_;
            if (num != null) {
                hashCode2 = (hashCode2 * 31) + num.intValue();
            }
            long j = this.requestTimeMs_;
            int hashCode3 = (((((hashCode2 * 31) + InternalNano.hashCode(this.logEvent)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + InternalNano.hashCode(this.serializedLogEvents);
            PlayLoggingClient.DeviceStatus deviceStatus = this.deviceStatus;
            int hashCode4 = (hashCode3 * 31) + (deviceStatus == null ? 0 : deviceStatus.hashCode());
            Metalog.PlayMetalog playMetalog = this.metalog;
            int hashCode5 = (hashCode4 * 31) + (playMetalog == null ? 0 : playMetalog.hashCode());
            long j2 = this.clientServerTimeAdjustmentMs_;
            int hashCode6 = ((((((hashCode5 * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.adid_.hashCode()) * 31) + (this.isLimitAdTrackingEnabled_ ? 1231 : 1237)) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode6 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            if (clientInfo != null) {
                output.writeMessageLite(1, clientInfo);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.logSource_) != null) {
                output.writeInt32(2, num.intValue());
            }
            PlayLogEvent[] playLogEventArr = this.logEvent;
            int i = 0;
            if (playLogEventArr != null && playLogEventArr.length > 0) {
                int i2 = 0;
                while (true) {
                    PlayLogEvent[] playLogEventArr2 = this.logEvent;
                    if (i2 >= playLogEventArr2.length) {
                        break;
                    }
                    PlayLogEvent playLogEvent = playLogEventArr2[i2];
                    if (playLogEvent != null) {
                        output.writeMessage(3, playLogEvent);
                    }
                    i2++;
                }
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeInt64(4, this.requestTimeMs_);
            }
            byte[][] bArr = this.serializedLogEvents;
            if (bArr != null && bArr.length > 0) {
                while (true) {
                    byte[][] bArr2 = this.serializedLogEvents;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        output.writeBytes(5, bArr3);
                    }
                    i++;
                }
            }
            PlayLoggingClient.DeviceStatus deviceStatus = this.deviceStatus;
            if (deviceStatus != null) {
                output.writeMessageLite(11, deviceStatus);
            }
            Metalog.PlayMetalog playMetalog = this.metalog;
            if (playMetalog != null) {
                output.writeMessage(12, playMetalog);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeSInt64(13, this.clientServerTimeAdjustmentMs_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeString(14, this.adid_);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeBool(15, this.isLimitAdTrackingEnabled_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            int computeSerializedSize = super.computeSerializedSize();
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            if (clientInfo != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(1, clientInfo);
            }
            if ((this.bitField0_ & 1) != 0 && (num = this.logSource_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(2, num.intValue());
            }
            PlayLogEvent[] playLogEventArr = this.logEvent;
            int i = 0;
            if (playLogEventArr != null && playLogEventArr.length > 0) {
                int i2 = computeSerializedSize;
                int i3 = 0;
                while (true) {
                    PlayLogEvent[] playLogEventArr2 = this.logEvent;
                    if (i3 >= playLogEventArr2.length) {
                        break;
                    }
                    PlayLogEvent playLogEvent = playLogEventArr2[i3];
                    if (playLogEvent != null) {
                        i2 += CodedOutputByteBufferNano.computeMessageSize(3, playLogEvent);
                    }
                    i3++;
                }
                computeSerializedSize = i2;
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, this.requestTimeMs_);
            }
            byte[][] bArr = this.serializedLogEvents;
            if (bArr != null && bArr.length > 0) {
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    byte[][] bArr2 = this.serializedLogEvents;
                    if (i >= bArr2.length) {
                        break;
                    }
                    byte[] bArr3 = bArr2[i];
                    if (bArr3 != null) {
                        i5++;
                        i4 += CodedOutputByteBufferNano.computeBytesSizeNoTag(bArr3);
                    }
                    i++;
                }
                computeSerializedSize = computeSerializedSize + i4 + (i5 * 1);
            }
            PlayLoggingClient.DeviceStatus deviceStatus = this.deviceStatus;
            if (deviceStatus != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(11, deviceStatus);
            }
            Metalog.PlayMetalog playMetalog = this.metalog;
            if (playMetalog != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(12, playMetalog);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeSInt64Size(13, this.clientServerTimeAdjustmentMs_);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(14, this.adid_);
            }
            if ((this.bitField0_ & 16) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(15, this.isLimitAdTrackingEnabled_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlayLogRequest mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 10:
                        PlayLoggingClient.ClientInfo clientInfo = (PlayLoggingClient.ClientInfo) input.readMessageLite(PlayLoggingClient.ClientInfo.parser());
                        PlayLoggingClient.ClientInfo clientInfo2 = this.clientInfo;
                        if (clientInfo2 != null) {
                            clientInfo = clientInfo2.toBuilder().mergeFrom((PlayLoggingClient.ClientInfo.Builder) clientInfo).build();
                        }
                        this.clientInfo = clientInfo;
                        break;
                    case 16:
                        this.bitField0_ |= 1;
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case -1:
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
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
                            case 50:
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
                            case 69:
                            case 70:
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                            case 76:
                            case 77:
                            case 78:
                            case 79:
                            case 80:
                            case 81:
                            case 82:
                            case 83:
                            case 84:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
                            case 110:
                            case 111:
                            case 112:
                            case 113:
                            case 114:
                            case 115:
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case 120:
                            case 121:
                            case 122:
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                            case 127:
                            case 128:
                            case 129:
                            case 130:
                            case 131:
                            case 132:
                            case 133:
                            case 134:
                            case 135:
                            case 136:
                            case 137:
                            case 138:
                            case 139:
                            case 140:
                            case 141:
                            case 142:
                            case 143:
                            case 144:
                            case 145:
                            case 146:
                            case 147:
                            case 148:
                            case 149:
                            case 150:
                            case 151:
                            case 152:
                            case 153:
                            case 154:
                            case 155:
                            case 156:
                            case 157:
                            case 158:
                            case 159:
                            case 160:
                            case 161:
                            case 162:
                            case 163:
                            case 164:
                            case 165:
                            case 166:
                            case 167:
                            case 168:
                            case 169:
                            case 170:
                            case 171:
                            case 172:
                            case 173:
                            case 174:
                            case 175:
                            case 176:
                            case 177:
                            case 178:
                            case 179:
                            case 180:
                            case 181:
                            case 182:
                            case 183:
                            case 184:
                            case 185:
                            case 186:
                            case 187:
                            case 188:
                            case 189:
                            case 190:
                            case 191:
                            case 192:
                            case 193:
                            case 194:
                            case 195:
                            case 196:
                            case 197:
                            case 198:
                            case 199:
                            case 200:
                            case 201:
                            case 202:
                            case 203:
                            case 204:
                            case 205:
                            case 206:
                            case 207:
                            case 208:
                            case 209:
                            case 210:
                            case 211:
                            case 212:
                            case 213:
                            case 214:
                            case 215:
                            case 216:
                            case 217:
                            case 218:
                            case 219:
                            case 220:
                            case 221:
                            case 222:
                            case 223:
                            case 224:
                            case 225:
                            case 226:
                            case 227:
                            case 228:
                            case 229:
                            case 230:
                            case 231:
                            case 232:
                            case 233:
                            case 234:
                            case 235:
                            case 236:
                            case 237:
                            case 238:
                            case 239:
                            case 240:
                            case 241:
                            case 242:
                            case 243:
                            case 244:
                            case 245:
                            case 246:
                            case 247:
                            case 248:
                            case 249:
                            case 250:
                            case 251:
                            case 252:
                            case 253:
                            case 254:
                            case 255:
                            case 256:
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                            case 261:
                            case 262:
                            case 263:
                            case 264:
                            case 265:
                            case 266:
                            case 267:
                            case 268:
                            case 269:
                            case 270:
                            case 271:
                            case 272:
                            case 273:
                            case 274:
                            case 275:
                            case 276:
                            case 277:
                            case 278:
                            case 279:
                            case 280:
                            case 281:
                            case 282:
                            case 283:
                            case 284:
                            case 285:
                            case 286:
                            case 287:
                            case 288:
                            case 289:
                            case 290:
                            case 291:
                            case 292:
                            case 293:
                            case 294:
                            case 295:
                            case 296:
                            case 297:
                            case 299:
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                            case 304:
                            case 305:
                            case 306:
                            case 307:
                            case 308:
                            case 309:
                            case 310:
                            case 311:
                            case 312:
                            case 313:
                            case 314:
                            case 315:
                            case 316:
                            case 317:
                            case 318:
                            case 319:
                            case 320:
                            case 321:
                            case 322:
                            case 323:
                            case 325:
                            case 326:
                            case 327:
                            case 328:
                            case 329:
                            case 330:
                            case 331:
                            case 332:
                            case 333:
                            case 334:
                            case 335:
                            case 336:
                            case 337:
                            case 338:
                            case 339:
                            case 340:
                            case 341:
                            case 342:
                            case 343:
                            case 344:
                            case 345:
                            case 346:
                            case 347:
                            case 348:
                            case 349:
                            case 350:
                            case 351:
                            case 352:
                            case 353:
                            case 354:
                            case 355:
                            case 356:
                            case 357:
                            case 358:
                            case 359:
                            case 360:
                            case 361:
                            case 362:
                            case 363:
                            case 364:
                            case 365:
                            case 366:
                            case 367:
                            case 368:
                            case 369:
                            case 370:
                            case 371:
                            case 372:
                            case 373:
                            case 374:
                            case 375:
                            case 376:
                            case 377:
                            case 378:
                            case 379:
                            case 380:
                            case 381:
                            case 382:
                            case 383:
                            case 384:
                            case 385:
                            case 386:
                            case 387:
                            case 388:
                            case 389:
                            case 390:
                            case 391:
                            case 392:
                            case 393:
                            case 394:
                            case 395:
                            case 396:
                            case 397:
                            case 398:
                            case 399:
                            case 400:
                            case 401:
                            case 402:
                            case 403:
                            case 404:
                            case 405:
                            case 406:
                            case 407:
                            case 408:
                            case 409:
                            case 410:
                            case 411:
                            case 412:
                            case 413:
                            case 414:
                            case 415:
                            case 416:
                            case 417:
                            case 418:
                            case 419:
                            case 420:
                            case 421:
                            case 422:
                            case 423:
                            case 424:
                            case 425:
                            case 426:
                            case 427:
                            case 428:
                            case 429:
                            case 430:
                            case 431:
                            case 432:
                            case 433:
                            case 434:
                            case 436:
                            case 437:
                            case 438:
                            case 439:
                            case 440:
                            case 441:
                            case 442:
                            case 443:
                            case 444:
                            case 445:
                            case 446:
                            case 447:
                            case 448:
                            case 449:
                            case 450:
                            case 451:
                            case 452:
                            case 453:
                            case 454:
                            case 455:
                            case 456:
                            case 457:
                            case 458:
                            case 459:
                            case 460:
                            case 461:
                            case 462:
                            case 463:
                            case 464:
                            case 465:
                            case 466:
                            case 467:
                            case 468:
                            case 469:
                            case 470:
                            case 471:
                            case 472:
                            case 473:
                            case 474:
                            case 475:
                            case 476:
                            case 477:
                            case 478:
                            case 479:
                            case 480:
                            case 481:
                            case 482:
                            case 483:
                            case 484:
                            case 485:
                            case 486:
                            case 487:
                            case 488:
                            case 489:
                            case 490:
                            case 491:
                            case 492:
                            case 493:
                            case 494:
                            case 495:
                            case 496:
                            case 497:
                            case 498:
                            case 499:
                            case 500:
                            case 501:
                            case 502:
                            case 503:
                            case 504:
                            case 505:
                            case 506:
                            case 507:
                            case 508:
                            case 509:
                            case 510:
                            case FrameMetricsAggregator.EVERY_DURATION /* 511 */:
                            case NotificationCompat.FLAG_GROUP_SUMMARY /* 512 */:
                            case 513:
                            case 514:
                            case 515:
                            case 516:
                            case 517:
                            case 518:
                            case 519:
                            case 520:
                            case 521:
                            case 522:
                            case 523:
                            case 524:
                            case 525:
                            case 526:
                            case 527:
                            case 528:
                            case 529:
                            case 530:
                            case 531:
                            case 532:
                            case 533:
                            case 534:
                            case 535:
                            case 536:
                            case 537:
                            case 538:
                            case 539:
                            case 540:
                            case 541:
                            case 543:
                            case 544:
                            case 545:
                            case 546:
                            case 547:
                            case 548:
                            case 549:
                            case 550:
                            case 551:
                            case 552:
                            case 553:
                            case 554:
                            case 555:
                            case 556:
                            case 557:
                            case 558:
                            case 559:
                            case 560:
                            case 561:
                            case 562:
                            case 563:
                            case 564:
                            case 565:
                            case 566:
                            case 567:
                            case 568:
                            case 569:
                            case 570:
                            case 571:
                            case 572:
                            case 573:
                            case 574:
                            case 575:
                            case 576:
                            case 577:
                            case 578:
                            case 579:
                            case 580:
                            case 581:
                            case 582:
                            case 583:
                            case 584:
                            case 585:
                            case 586:
                            case 587:
                            case 588:
                            case 589:
                            case 590:
                            case 591:
                            case 593:
                            case 594:
                            case 595:
                            case 596:
                            case 597:
                            case 598:
                            case 599:
                            case 600:
                            case 601:
                            case 602:
                            case 603:
                            case 604:
                            case 605:
                            case 606:
                            case 607:
                            case 608:
                            case 609:
                            case 610:
                            case 611:
                            case 612:
                            case 613:
                            case 614:
                            case 615:
                            case 616:
                            case 617:
                            case 618:
                            case 619:
                            case 621:
                            case 622:
                            case 623:
                            case 624:
                            case 625:
                            case 626:
                            case 627:
                            case 628:
                            case 629:
                            case 630:
                            case 631:
                            case 632:
                            case 633:
                            case 634:
                            case 635:
                            case 636:
                            case 637:
                            case 638:
                            case 639:
                            case 640:
                            case 641:
                            case 642:
                            case 643:
                            case 644:
                            case 645:
                            case 646:
                            case 647:
                            case 648:
                            case 649:
                            case 650:
                            case 651:
                            case 652:
                            case 653:
                            case 654:
                            case 655:
                            case 656:
                            case 657:
                            case 658:
                            case 659:
                            case 660:
                            case 661:
                            case 662:
                            case 663:
                            case 664:
                            case 665:
                            case 666:
                            case 667:
                            case 668:
                            case 669:
                            case 670:
                            case 671:
                            case 672:
                            case 673:
                            case 674:
                            case 675:
                            case 676:
                            case 677:
                            case 678:
                            case 679:
                            case 680:
                            case 681:
                            case 682:
                            case 683:
                            case 684:
                            case 685:
                            case 686:
                            case 687:
                            case 688:
                            case 689:
                            case 690:
                            case 691:
                            case 692:
                            case 693:
                            case 694:
                            case 695:
                            case 696:
                            case 697:
                            case 698:
                            case 699:
                            case 700:
                            case 701:
                            case 702:
                            case 703:
                            case 704:
                            case 705:
                            case 706:
                            case 707:
                            case 708:
                            case 709:
                            case 710:
                            case 711:
                            case 712:
                            case 713:
                            case 714:
                            case 715:
                            case 716:
                            case 717:
                            case 718:
                            case 719:
                            case 720:
                            case 721:
                            case 722:
                            case 723:
                            case 724:
                            case 725:
                            case 726:
                            case 727:
                            case 728:
                            case 729:
                            case 730:
                            case 731:
                            case 732:
                            case 733:
                            case 734:
                            case 735:
                            case 736:
                            case 737:
                            case 738:
                            case 739:
                            case 740:
                            case 741:
                            case 742:
                            case 743:
                            case 744:
                            case 745:
                            case 746:
                            case 747:
                            case 748:
                            case 749:
                            case 750:
                            case 751:
                            case 752:
                            case 753:
                            case 754:
                            case 755:
                            case 756:
                            case 757:
                            case 758:
                            case 759:
                            case 760:
                            case 761:
                            case 762:
                            case 763:
                            case 764:
                            case 765:
                            case 766:
                            case 767:
                            case 768:
                            case 769:
                            case 770:
                            case 771:
                            case 772:
                            case 773:
                            case 774:
                            case 775:
                            case 776:
                            case 777:
                            case 778:
                            case 779:
                            case 780:
                            case 781:
                            case 782:
                            case 783:
                            case 784:
                            case 785:
                            case 786:
                            case 787:
                            case 788:
                            case 789:
                            case 790:
                            case 791:
                            case 792:
                            case 793:
                            case 794:
                            case 795:
                            case 796:
                            case 797:
                            case 798:
                            case 799:
                            case 800:
                            case 801:
                            case 802:
                            case 803:
                            case 804:
                            case 805:
                            case 806:
                            case 807:
                            case 808:
                            case 809:
                            case 810:
                            case 811:
                            case 812:
                            case 813:
                            case 814:
                            case 815:
                            case 816:
                            case 817:
                            case 818:
                            case 819:
                            case 820:
                            case 821:
                            case 822:
                            case 823:
                            case 824:
                            case 825:
                            case 826:
                            case 827:
                            case 828:
                            case 829:
                            case 830:
                            case 831:
                            case 832:
                            case 833:
                            case 834:
                            case 835:
                            case 836:
                            case 837:
                            case 838:
                            case 840:
                            case 841:
                            case 842:
                            case 843:
                            case 844:
                            case 845:
                            case 846:
                            case 847:
                            case 848:
                            case 849:
                            case 850:
                            case 851:
                            case 852:
                            case 853:
                            case 854:
                            case 855:
                            case 856:
                            case 857:
                            case 858:
                            case 859:
                            case 860:
                            case 861:
                            case 862:
                            case 863:
                            case 864:
                            case 865:
                            case 866:
                            case 867:
                            case 868:
                            case 869:
                            case 870:
                            case 871:
                            case 872:
                            case 873:
                            case 874:
                            case 875:
                            case 876:
                            case 877:
                            case 878:
                            case 879:
                            case 880:
                            case 881:
                            case 882:
                            case 883:
                            case 884:
                            case 885:
                            case 886:
                            case 887:
                            case 888:
                            case 889:
                            case 890:
                            case 891:
                            case 892:
                            case 893:
                            case 894:
                            case 895:
                            case 896:
                            case 897:
                            case 898:
                            case 899:
                            case 900:
                            case 901:
                            case 902:
                            case 903:
                            case 904:
                            case 905:
                            case 906:
                            case 907:
                            case 908:
                            case 909:
                            case 910:
                            case 911:
                            case 912:
                            case 913:
                            case 914:
                            case 915:
                            case 916:
                            case 917:
                            case 918:
                            case 919:
                            case 920:
                            case 921:
                            case 922:
                            case 923:
                            case 924:
                            case 925:
                            case 926:
                            case 927:
                            case 928:
                            case 929:
                            case 930:
                            case 931:
                            case 932:
                            case 933:
                            case 934:
                            case 935:
                            case 936:
                            case 937:
                            case 938:
                            case 939:
                            case 940:
                            case 941:
                            case 942:
                            case 943:
                            case 944:
                            case 945:
                            case 946:
                            case 947:
                            case 948:
                            case 949:
                            case 950:
                            case 951:
                            case 952:
                            case 953:
                            case 954:
                            case 955:
                            case 956:
                            case 957:
                            case 958:
                            case 959:
                            case 960:
                            case 961:
                            case 962:
                            case 963:
                            case 964:
                            case 965:
                            case 966:
                            case 967:
                            case 968:
                            case 969:
                            case 970:
                            case 971:
                            case 972:
                            case 973:
                            case 974:
                            case 975:
                            case 976:
                            case 977:
                            case 978:
                            case 979:
                            case 980:
                            case 981:
                            case 982:
                            case 983:
                            case 984:
                            case 985:
                            case 986:
                            case 987:
                            case 988:
                            case 989:
                            case 990:
                            case 991:
                            case 992:
                            case 993:
                            case 994:
                            case 995:
                            case 996:
                            case 997:
                            case 998:
                            case 999:
                            case 1000:
                            case 1001:
                            case 1002:
                            case 1003:
                            case 1004:
                            case 1005:
                            case 1006:
                            case 1007:
                            case 1008:
                            case 1009:
                            case 1010:
                            case 1011:
                            case 1012:
                            case 1013:
                            case 1014:
                            case 1015:
                            case 1016:
                            case 1017:
                            case 1018:
                            case 1019:
                            case 1020:
                            case 1021:
                            case 1022:
                            case 1023:
                            case 1024:
                            case 1025:
                            case 1026:
                            case 1027:
                            case 1028:
                            case 1029:
                            case 1030:
                            case 1031:
                            case 1032:
                            case 1033:
                            case 1034:
                            case 1035:
                            case 1036:
                            case 1037:
                            case 1038:
                            case 1039:
                            case 1040:
                            case 1041:
                            case 1042:
                            case 1043:
                            case 1044:
                            case 1045:
                            case 1046:
                            case 1047:
                            case 1048:
                            case 1049:
                            case 1050:
                            case 1051:
                            case 1052:
                            case 1053:
                            case 1054:
                            case 1055:
                            case 1056:
                            case 1057:
                            case 1058:
                            case 1059:
                            case 1060:
                            case 1061:
                            case 1062:
                            case 1063:
                            case 1064:
                            case 1065:
                            case 1066:
                            case 1067:
                            case 1068:
                            case 1069:
                            case 1070:
                            case 1071:
                            case 1072:
                            case 1073:
                            case 1074:
                            case 1075:
                            case 1076:
                            case 1077:
                            case 1078:
                            case 1079:
                            case 1080:
                            case 1081:
                            case 1082:
                            case 1083:
                            case 1084:
                            case 1085:
                            case 1086:
                            case 1087:
                            case 1088:
                            case 1089:
                            case 1090:
                            case 1091:
                            case 1092:
                            case 1093:
                            case 1094:
                            case 1095:
                            case 1096:
                            case 1097:
                            case 1098:
                            case 1099:
                            case 1100:
                            case 1101:
                            case 1102:
                            case 1103:
                            case 1104:
                            case 1105:
                            case 1106:
                            case 1107:
                            case 1108:
                            case 1109:
                            case 1110:
                            case 1111:
                            case 1112:
                            case 1113:
                            case 1114:
                            case 1115:
                            case 1116:
                            case 1117:
                            case 1118:
                            case 1119:
                            case 1120:
                            case 1121:
                            case 1122:
                            case 1123:
                            case 1124:
                            case 1125:
                            case 1126:
                            case 1127:
                            case 1128:
                            case 1129:
                            case 1130:
                            case 1131:
                            case 1132:
                            case 1133:
                            case 1134:
                            case 1135:
                            case 1136:
                            case 1137:
                            case 1138:
                            case 1139:
                            case 1140:
                            case 1141:
                            case 1142:
                            case 1143:
                            case 1144:
                            case 1145:
                            case 1146:
                            case 1147:
                            case 1148:
                            case 1149:
                            case 1150:
                            case 1151:
                            case 1152:
                            case 1153:
                            case 1154:
                            case 1155:
                            case 1156:
                            case 1157:
                            case 1158:
                            case 1159:
                            case 1160:
                            case 1161:
                            case 1162:
                            case 1163:
                            case 1164:
                            case 1165:
                            case 1166:
                            case 1167:
                            case 1168:
                            case 1169:
                            case 1170:
                            case 1171:
                            case 1172:
                            case 1173:
                            case 1174:
                            case 1175:
                            case 1176:
                            case 1177:
                            case 1178:
                            case 1179:
                            case 1180:
                            case 1181:
                            case 1182:
                            case 1183:
                            case 1184:
                            case 1185:
                            case 1186:
                            case 1187:
                            case 1188:
                            case 1189:
                            case 1190:
                            case 1191:
                            case 1192:
                            case 1193:
                            case 1194:
                            case 1195:
                            case 1196:
                            case 1197:
                            case 1198:
                            case 1199:
                            case 1200:
                            case 1201:
                                this.logSource_ = Integer.valueOf(readInt32);
                                this.bitField0_ |= 1;
                                continue;
                            case 298:
                            case 324:
                            case 435:
                            case 542:
                            case 592:
                            case 620:
                            case 839:
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 26:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                        PlayLogEvent[] playLogEventArr = this.logEvent;
                        int length = playLogEventArr == null ? 0 : playLogEventArr.length;
                        int i = repeatedFieldArrayLength + length;
                        PlayLogEvent[] playLogEventArr2 = new PlayLogEvent[i];
                        if (length != 0) {
                            System.arraycopy(this.logEvent, 0, playLogEventArr2, 0, length);
                        }
                        while (length < i - 1) {
                            playLogEventArr2[length] = new PlayLogEvent();
                            input.readMessage(playLogEventArr2[length]);
                            input.readTag();
                            length++;
                        }
                        playLogEventArr2[length] = new PlayLogEvent();
                        input.readMessage(playLogEventArr2[length]);
                        this.logEvent = playLogEventArr2;
                        break;
                    case 32:
                        this.requestTimeMs_ = input.readInt64();
                        this.bitField0_ |= 2;
                        break;
                    case 42:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 42);
                        byte[][] bArr = this.serializedLogEvents;
                        int length2 = bArr == null ? 0 : bArr.length;
                        int i2 = repeatedFieldArrayLength2 + length2;
                        byte[][] bArr2 = new byte[i2][];
                        if (length2 != 0) {
                            System.arraycopy(this.serializedLogEvents, 0, bArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            bArr2[length2] = input.readBytes();
                            input.readTag();
                            length2++;
                        }
                        bArr2[length2] = input.readBytes();
                        this.serializedLogEvents = bArr2;
                        break;
                    case 90:
                        PlayLoggingClient.DeviceStatus deviceStatus = (PlayLoggingClient.DeviceStatus) input.readMessageLite(PlayLoggingClient.DeviceStatus.parser());
                        PlayLoggingClient.DeviceStatus deviceStatus2 = this.deviceStatus;
                        if (deviceStatus2 != null) {
                            deviceStatus = deviceStatus2.toBuilder().mergeFrom((PlayLoggingClient.DeviceStatus.Builder) deviceStatus).build();
                        }
                        this.deviceStatus = deviceStatus;
                        break;
                    case 98:
                        if (this.metalog == null) {
                            this.metalog = new Metalog.PlayMetalog();
                        }
                        input.readMessage(this.metalog);
                        break;
                    case 104:
                        this.clientServerTimeAdjustmentMs_ = input.readSInt64();
                        this.bitField0_ |= 4;
                        break;
                    case 114:
                        this.adid_ = input.readString();
                        this.bitField0_ |= 8;
                        break;
                    case 120:
                        this.isLimitAdTrackingEnabled_ = input.readBool();
                        this.bitField0_ |= 16;
                        break;
                    default:
                        if (super.storeUnknownField(input, readTag)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class PlayLogEvent extends ExtendableMessageNano<PlayLogEvent> {
        private static volatile com.google.android.play.analytics.nano.PlayLoggingClient.PlayLogEvent[] _emptyArray;

        public com.google.android.play.analytics.nano.PlayLoggingClient.ClientInfo clientInfo;

        public com.google.android.play.analytics.nano.PlayLoggingClient.ActiveExperiments exp;

        public com.google.android.play.analytics.nano.PlayLoggingClient.PlayCommonInfo playCommonInfo;

        public java.lang.String sourceExtensionJs_;

        public java.lang.String sourceExtensionJson_;

        public com.google.android.play.analytics.nano.PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealth;

        public java.lang.String tag_;

        public java.lang.String testId_;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.android.play.analytics.nano.PlayLoggingClient.LogEventKeyValues[] value;


        public int bitField0_;

        public int cachedSize;


        public int eventCode_;

        public int eventFlowId_;

        public long eventTimeFixedMs_;

        public long eventTimeMs_;


        public boolean isTimeFixRequired_;

        public boolean isUserInitiated_;




        public byte[] sourceExtension_;

        public byte[] store_;




        public long timezoneOffsetSeconds_;






        public static PlayLogEvent[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    if (_emptyArray == null) {
                        _emptyArray = new PlayLogEvent[0];
                    }
                }
            }
            return _emptyArray;
        }

        public PlayLogEvent setEventTimeMs(long value) {
            this.bitField0_ |= 1;
            this.eventTimeMs_ = value;
            return this;
        }

        public PlayLogEvent setTag(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 2;
            this.tag_ = value;
            return this;
        }

        public PlayLogEvent setSourceExtension(byte[] value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 64;
            this.sourceExtension_ = value;
            return this;
        }

        public PlayLogEvent setTimezoneOffsetSeconds(long value) {
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.timezoneOffsetSeconds_ = value;
            return this;
        }

        public PlayLogEvent setTestId(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 1024;
            this.testId_ = value;
            return this;
        }

        public PlayLogEvent setIsTimeFixRequired(boolean value) {
            this.bitField0_ |= 2048;
            this.isTimeFixRequired_ = value;
            return this;
        }

        public PlayLogEvent setEventTimeFixedMs(long value) {
            this.bitField0_ |= 4096;
            this.eventTimeFixedMs_ = value;
            return this;
        }

        public PlayLogEvent() {
            clear();
        }

        public PlayLogEvent clear() {
            this.bitField0_ = 0;
            this.eventTimeMs_ = 0L;
            this.tag_ = "";
            this.eventCode_ = 0;
            this.eventFlowId_ = 0;
            this.isUserInitiated_ = false;
            this.value = LogEventKeyValues.emptyArray();
            this.store_ = WireFormatNano.EMPTY_BYTES;
            this.sourceExtension_ = WireFormatNano.EMPTY_BYTES;
            this.sourceExtensionJs_ = "";
            this.sourceExtensionJson_ = "";
            this.exp = null;
            this.timezoneOffsetSeconds_ = 180000L;
            this.systemHealth = null;
            this.testId_ = "";
            this.clientInfo = null;
            this.playCommonInfo = null;
            this.isTimeFixRequired_ = false;
            this.eventTimeFixedMs_ = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlayLogEvent) {
                PlayLogEvent playLogEvent = (PlayLogEvent) o;
                int i = this.bitField0_;
                int i2 = i & 1;
                int i3 = playLogEvent.bitField0_;
                if (i2 == (i3 & 1) && this.eventTimeMs_ == playLogEvent.eventTimeMs_ && (i & 2) == (i3 & 2) && this.tag_.equals(playLogEvent.tag_)) {
                    int i4 = this.bitField0_;
                    int i5 = i4 & 4;
                    int i6 = playLogEvent.bitField0_;
                    if (i5 == (i6 & 4) && this.eventCode_ == playLogEvent.eventCode_ && (i4 & 8) == (i6 & 8) && this.eventFlowId_ == playLogEvent.eventFlowId_ && (i4 & 16) == (i6 & 16) && this.isUserInitiated_ == playLogEvent.isUserInitiated_ && InternalNano.equals(this.value, playLogEvent.value) && (this.bitField0_ & 32) == (playLogEvent.bitField0_ & 32) && Arrays.equals(this.store_, playLogEvent.store_) && (this.bitField0_ & 64) == (playLogEvent.bitField0_ & 64) && Arrays.equals(this.sourceExtension_, playLogEvent.sourceExtension_) && (this.bitField0_ & 128) == (playLogEvent.bitField0_ & 128) && this.sourceExtensionJs_.equals(playLogEvent.sourceExtensionJs_) && (this.bitField0_ & 256) == (playLogEvent.bitField0_ & 256) && this.sourceExtensionJson_.equals(playLogEvent.sourceExtensionJson_)) {
                        PlayLoggingClient.ActiveExperiments activeExperiments = this.exp;
                        if (activeExperiments == null) {
                            if (playLogEvent.exp != null) {
                                return false;
                            }
                        } else if (!activeExperiments.equals(playLogEvent.exp)) {
                            return false;
                        }
                        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) == (playLogEvent.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) && this.timezoneOffsetSeconds_ == playLogEvent.timezoneOffsetSeconds_) {
                            PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealth;
                            if (playSystemHealthMetric == null) {
                                if (playLogEvent.systemHealth != null) {
                                    return false;
                                }
                            } else if (!playSystemHealthMetric.equals(playLogEvent.systemHealth)) {
                                return false;
                            }
                            if ((this.bitField0_ & 1024) == (playLogEvent.bitField0_ & 1024) && this.testId_.equals(playLogEvent.testId_)) {
                                PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
                                if (clientInfo == null) {
                                    if (playLogEvent.clientInfo != null) {
                                        return false;
                                    }
                                } else if (!clientInfo.equals(playLogEvent.clientInfo)) {
                                    return false;
                                }
                                PlayCommonInfo playCommonInfo = this.playCommonInfo;
                                if (playCommonInfo == null) {
                                    if (playLogEvent.playCommonInfo != null) {
                                        return false;
                                    }
                                } else if (!playCommonInfo.equals(playLogEvent.playCommonInfo)) {
                                    return false;
                                }
                                int i7 = this.bitField0_;
                                int i8 = i7 & 2048;
                                int i9 = playLogEvent.bitField0_;
                                if (i8 == (i9 & 2048) && this.isTimeFixRequired_ == playLogEvent.isTimeFixRequired_ && (i7 & 4096) == (i9 & 4096) && this.eventTimeFixedMs_ == playLogEvent.eventTimeFixedMs_) {
                                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                        return playLogEvent.unknownFieldData == null || playLogEvent.unknownFieldData.isEmpty();
                                    }
                                    return this.unknownFieldData.equals(playLogEvent.unknownFieldData);
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            long j = this.eventTimeMs_;
            int hashCode = ((((((((((((((((((((527 + getClass().getName().hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.tag_.hashCode()) * 31) + this.eventCode_) * 31) + this.eventFlowId_) * 31) + (this.isUserInitiated_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.value)) * 31) + Arrays.hashCode(this.store_)) * 31) + Arrays.hashCode(this.sourceExtension_)) * 31) + this.sourceExtensionJs_.hashCode()) * 31) + this.sourceExtensionJson_.hashCode();
            PlayLoggingClient.ActiveExperiments activeExperiments = this.exp;
            int i = hashCode * 31;
            int i2 = 0;
            int hashCode2 = activeExperiments == null ? 0 : activeExperiments.hashCode();
            long j2 = this.timezoneOffsetSeconds_;
            int i3 = ((i + hashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)));
            PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealth;
            int hashCode3 = (((i3 * 31) + (playSystemHealthMetric == null ? 0 : playSystemHealthMetric.hashCode())) * 31) + this.testId_.hashCode();
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            int hashCode4 = (hashCode3 * 31) + (clientInfo == null ? 0 : clientInfo.hashCode());
            PlayCommonInfo playCommonInfo = this.playCommonInfo;
            int hashCode5 = ((hashCode4 * 31) + (playCommonInfo == null ? 0 : playCommonInfo.hashCode())) * 31;
            int i4 = this.isTimeFixRequired_ ? 1231 : 1237;
            long j3 = this.eventTimeFixedMs_;
            int i5 = (((hashCode5 + i4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i2 = this.unknownFieldData.hashCode();
            }
            return i5 + i2;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeInt64(1, this.eventTimeMs_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(2, this.tag_);
            }
            LogEventKeyValues[] logEventKeyValuesArr = this.value;
            if (logEventKeyValuesArr != null && logEventKeyValuesArr.length > 0) {
                int i = 0;
                while (true) {
                    LogEventKeyValues[] logEventKeyValuesArr2 = this.value;
                    if (i >= logEventKeyValuesArr2.length) {
                        break;
                    }
                    LogEventKeyValues logEventKeyValues = logEventKeyValuesArr2[i];
                    if (logEventKeyValues != null) {
                        output.writeMessage(3, logEventKeyValues);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeBytes(4, this.store_);
            }
            if ((this.bitField0_ & 64) != 0) {
                output.writeBytes(6, this.sourceExtension_);
            }
            PlayLoggingClient.ActiveExperiments activeExperiments = this.exp;
            if (activeExperiments != null) {
                output.writeMessageLite(7, activeExperiments);
            }
            if ((this.bitField0_ & 128) != 0) {
                output.writeString(8, this.sourceExtensionJs_);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeBool(10, this.isUserInitiated_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeInt32(11, this.eventCode_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeInt32(12, this.eventFlowId_);
            }
            if ((this.bitField0_ & 256) != 0) {
                output.writeString(13, this.sourceExtensionJson_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                output.writeSInt64(15, this.timezoneOffsetSeconds_);
            }
            PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealth;
            if (playSystemHealthMetric != null) {
                output.writeMessage(16, playSystemHealthMetric);
            }
            if ((this.bitField0_ & 1024) != 0) {
                output.writeString(17, this.testId_);
            }
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            if (clientInfo != null) {
                output.writeMessageLite(18, clientInfo);
            }
            PlayCommonInfo playCommonInfo = this.playCommonInfo;
            if (playCommonInfo != null) {
                output.writeMessage(19, playCommonInfo);
            }
            if ((this.bitField0_ & 2048) != 0) {
                output.writeBool(20, this.isTimeFixRequired_);
            }
            if ((this.bitField0_ & 4096) != 0) {
                output.writeInt64(21, this.eventTimeFixedMs_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, this.eventTimeMs_);
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.tag_);
            }
            LogEventKeyValues[] logEventKeyValuesArr = this.value;
            if (logEventKeyValuesArr != null && logEventKeyValuesArr.length > 0) {
                int i = 0;
                while (true) {
                    LogEventKeyValues[] logEventKeyValuesArr2 = this.value;
                    if (i >= logEventKeyValuesArr2.length) {
                        break;
                    }
                    LogEventKeyValues logEventKeyValues = logEventKeyValuesArr2[i];
                    if (logEventKeyValues != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, logEventKeyValues);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.store_);
            }
            if ((this.bitField0_ & 64) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(6, this.sourceExtension_);
            }
            PlayLoggingClient.ActiveExperiments activeExperiments = this.exp;
            if (activeExperiments != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(7, activeExperiments);
            }
            if ((this.bitField0_ & 128) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(8, this.sourceExtensionJs_);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(10, this.isUserInitiated_);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(11, this.eventCode_);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, this.eventFlowId_);
            }
            if ((this.bitField0_ & 256) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.sourceExtensionJson_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeSInt64Size(15, this.timezoneOffsetSeconds_);
            }
            PlaySystemHealthMetricProto.PlaySystemHealthMetric playSystemHealthMetric = this.systemHealth;
            if (playSystemHealthMetric != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(16, playSystemHealthMetric);
            }
            if ((this.bitField0_ & 1024) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, this.testId_);
            }
            PlayLoggingClient.ClientInfo clientInfo = this.clientInfo;
            if (clientInfo != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(18, clientInfo);
            }
            PlayCommonInfo playCommonInfo = this.playCommonInfo;
            if (playCommonInfo != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(19, playCommonInfo);
            }
            if ((this.bitField0_ & 2048) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(20, this.isTimeFixRequired_);
            }
            if ((this.bitField0_ & 4096) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(21, this.eventTimeFixedMs_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlayLogEvent mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.eventTimeMs_ = input.readInt64();
                        this.bitField0_ |= 1;
                        break;
                    case 18:
                        this.tag_ = input.readString();
                        this.bitField0_ |= 2;
                        break;
                    case 26:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                        LogEventKeyValues[] logEventKeyValuesArr = this.value;
                        int length = logEventKeyValuesArr == null ? 0 : logEventKeyValuesArr.length;
                        int i = repeatedFieldArrayLength + length;
                        LogEventKeyValues[] logEventKeyValuesArr2 = new LogEventKeyValues[i];
                        if (length != 0) {
                            System.arraycopy(this.value, 0, logEventKeyValuesArr2, 0, length);
                        }
                        while (length < i - 1) {
                            logEventKeyValuesArr2[length] = new LogEventKeyValues();
                            input.readMessage(logEventKeyValuesArr2[length]);
                            input.readTag();
                            length++;
                        }
                        logEventKeyValuesArr2[length] = new LogEventKeyValues();
                        input.readMessage(logEventKeyValuesArr2[length]);
                        this.value = logEventKeyValuesArr2;
                        break;
                    case 34:
                        this.store_ = input.readBytes();
                        this.bitField0_ |= 32;
                        break;
                    case 50:
                        this.sourceExtension_ = input.readBytes();
                        this.bitField0_ |= 64;
                        break;
                    case 58:
                        PlayLoggingClient.ActiveExperiments activeExperiments = (PlayLoggingClient.ActiveExperiments) input.readMessageLite(PlayLoggingClient.ActiveExperiments.parser());
                        PlayLoggingClient.ActiveExperiments activeExperiments2 = this.exp;
                        if (activeExperiments2 != null) {
                            activeExperiments = activeExperiments2.toBuilder().mergeFrom((PlayLoggingClient.ActiveExperiments.Builder) activeExperiments).build();
                        }
                        this.exp = activeExperiments;
                        break;
                    case 66:
                        this.sourceExtensionJs_ = input.readString();
                        this.bitField0_ |= 128;
                        break;
                    case 80:
                        this.isUserInitiated_ = input.readBool();
                        this.bitField0_ |= 16;
                        break;
                    case 88:
                        this.eventCode_ = input.readInt32();
                        this.bitField0_ |= 4;
                        break;
                    case 96:
                        this.eventFlowId_ = input.readInt32();
                        this.bitField0_ |= 8;
                        break;
                    case 106:
                        this.sourceExtensionJson_ = input.readString();
                        this.bitField0_ |= 256;
                        break;
                    case 120:
                        this.timezoneOffsetSeconds_ = input.readSInt64();
                        this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                        break;
                    case 130:
                        if (this.systemHealth == null) {
                            this.systemHealth = new PlaySystemHealthMetricProto.PlaySystemHealthMetric();
                        }
                        input.readMessage(this.systemHealth);
                        break;
                    case 138:
                        this.testId_ = input.readString();
                        this.bitField0_ |= 1024;
                        break;
                    case 146:
                        PlayLoggingClient.ClientInfo clientInfo = (PlayLoggingClient.ClientInfo) input.readMessageLite(PlayLoggingClient.ClientInfo.parser());
                        PlayLoggingClient.ClientInfo clientInfo2 = this.clientInfo;
                        if (clientInfo2 != null) {
                            clientInfo = clientInfo2.toBuilder().mergeFrom((PlayLoggingClient.ClientInfo.Builder) clientInfo).build();
                        }
                        this.clientInfo = clientInfo;
                        break;
                    case 154:
                        if (this.playCommonInfo == null) {
                            this.playCommonInfo = new PlayCommonInfo();
                        }
                        input.readMessage(this.playCommonInfo);
                        break;
                    case 160:
                        this.isTimeFixRequired_ = input.readBool();
                        this.bitField0_ |= 2048;
                        break;
                    case 168:
                        this.eventTimeFixedMs_ = input.readInt64();
                        this.bitField0_ |= 4096;
                        break;
                    default:
                        if (super.storeUnknownField(input, readTag)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class LogEventKeyValues extends ExtendableMessageNano<LogEventKeyValues> {
        private static volatile com.google.android.play.analytics.nano.PlayLoggingClient.LogEventKeyValues[] _emptyArray;

        public java.lang.String key_;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public java.lang.String value_;


        public int bitField0_;

        public int cachedSize;







        public static LogEventKeyValues[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    if (_emptyArray == null) {
                        _emptyArray = new LogEventKeyValues[0];
                    }
                }
            }
            return _emptyArray;
        }

        public LogEventKeyValues setKey(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 1;
            this.key_ = value;
            return this;
        }

        public LogEventKeyValues setValue(String value) {
            if (value == null) {
                throw null;
            }
            this.bitField0_ |= 2;
            this.value_ = value;
            return this;
        }

        public LogEventKeyValues() {
            clear();
        }

        public LogEventKeyValues clear() {
            this.bitField0_ = 0;
            this.key_ = "";
            this.value_ = "";
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof LogEventKeyValues) {
                LogEventKeyValues logEventKeyValues = (LogEventKeyValues) o;
                if ((this.bitField0_ & 1) == (logEventKeyValues.bitField0_ & 1) && this.key_.equals(logEventKeyValues.key_) && (this.bitField0_ & 2) == (logEventKeyValues.bitField0_ & 2) && this.value_.equals(logEventKeyValues.value_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return logEventKeyValues.unknownFieldData == null || logEventKeyValues.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(logEventKeyValues.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int hashCode = (((((527 + getClass().getName().hashCode()) * 31) + this.key_.hashCode()) * 31) + this.value_.hashCode()) * 31;
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                i = 0;
            } else {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeString(1, this.key_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(2, this.value_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.key_);
            }
            if ((this.bitField0_ & 2) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.value_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public LogEventKeyValues mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    this.key_ = input.readString();
                    this.bitField0_ |= 1;
                } else if (readTag != 18) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.value_ = input.readString();
                    this.bitField0_ |= 2;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class PlayCommonInfo extends ExtendableMessageNano<PlayCommonInfo> {
        public java.lang.String androidAdvertisingId_;

        public java.lang.Integer deviceOrientation_;

        public com.google.android.play.analytics.nano.PlayLoggingClient.NetworkInfo networkInfo;

        public com.google.android.play.analytics.nano.PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo;

        public com.google.protobuf.nano.FieldArray unknownFieldData;


        public int bitField0_;

        public int cachedSize;


        public boolean isAppInForeground_;

        public boolean isDeviceInRetailMode_;

        public boolean isDeviceInteractive_;

        public boolean limitAdTrackingEnabled_;



        public int[] testCode;





        public PlayCommonInfo setDeviceOrientation(OrientationTypeProto.OrientationType.Id value) {
            this.deviceOrientation_ = value == null ? null : Integer.valueOf(value.getNumber());
            this.bitField0_ |= 1;
            return this;
        }

        public boolean hasDeviceOrientation() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasIsDeviceInteractive() {
            return (this.bitField0_ & 2) != 0;
        }

        public PlayCommonInfo setIsDeviceInteractive(boolean value) {
            this.bitField0_ |= 2;
            this.isDeviceInteractive_ = value;
            return this;
        }

        public boolean hasIsAppInForeground() {
            return (this.bitField0_ & 4) != 0;
        }

        public PlayCommonInfo setIsAppInForeground(boolean value) {
            this.bitField0_ |= 4;
            this.isAppInForeground_ = value;
            return this;
        }

        public boolean hasIsDeviceInRetailMode() {
            return (this.bitField0_ & 32) != 0;
        }

        public PlayCommonInfo setIsDeviceInRetailMode(boolean value) {
            this.bitField0_ |= 32;
            this.isDeviceInRetailMode_ = value;
            return this;
        }

        public PlayCommonInfo() {
            clear();
        }

        public PlayCommonInfo clear() {
            this.bitField0_ = 0;
            this.deviceOrientation_ = OrientationTypeProto.OrientationType.Id.ORIENTATION_UNDEFINED == null ? null : Integer.valueOf(OrientationTypeProto.OrientationType.Id.ORIENTATION_UNDEFINED.getNumber());
            this.isDeviceInteractive_ = false;
            this.isAppInForeground_ = false;
            this.testCode = WireFormatNano.EMPTY_INT_ARRAY;
            this.androidAdvertisingId_ = "";
            this.limitAdTrackingEnabled_ = false;
            this.isDeviceInRetailMode_ = false;
            this.networkInfo = null;
            this.playPassSubscriptionInfo = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlayCommonInfo) {
                PlayCommonInfo playCommonInfo = (PlayCommonInfo) o;
                int i = this.bitField0_;
                int i2 = i & 1;
                int i3 = playCommonInfo.bitField0_;
                if (i2 == (i3 & 1) && this.deviceOrientation_ == playCommonInfo.deviceOrientation_ && (i & 2) == (i3 & 2) && this.isDeviceInteractive_ == playCommonInfo.isDeviceInteractive_ && (i & 4) == (i3 & 4) && this.isAppInForeground_ == playCommonInfo.isAppInForeground_ && InternalNano.equals(this.testCode, playCommonInfo.testCode) && (this.bitField0_ & 8) == (playCommonInfo.bitField0_ & 8) && this.androidAdvertisingId_.equals(playCommonInfo.androidAdvertisingId_)) {
                    int i4 = this.bitField0_;
                    int i5 = i4 & 16;
                    int i6 = playCommonInfo.bitField0_;
                    if (i5 == (i6 & 16) && this.limitAdTrackingEnabled_ == playCommonInfo.limitAdTrackingEnabled_ && (i4 & 32) == (i6 & 32) && this.isDeviceInRetailMode_ == playCommonInfo.isDeviceInRetailMode_) {
                        PlayLoggingClient.NetworkInfo networkInfo = this.networkInfo;
                        if (networkInfo == null) {
                            if (playCommonInfo.networkInfo != null) {
                                return false;
                            }
                        } else if (!networkInfo.equals(playCommonInfo.networkInfo)) {
                            return false;
                        }
                        PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo = this.playPassSubscriptionInfo;
                        if (playPassSubscriptionInfo == null) {
                            if (playCommonInfo.playPassSubscriptionInfo != null) {
                                return false;
                            }
                        } else if (!playPassSubscriptionInfo.equals(playCommonInfo.playPassSubscriptionInfo)) {
                            return false;
                        }
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return playCommonInfo.unknownFieldData == null || playCommonInfo.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(playCommonInfo.unknownFieldData);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            Integer num = this.deviceOrientation_;
            if (num != null) {
                hashCode = (hashCode * 31) + num.intValue();
            }
            int hashCode2 = ((((((((((hashCode * 31) + (this.isDeviceInteractive_ ? 1231 : 1237)) * 31) + (this.isAppInForeground_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.testCode)) * 31) + this.androidAdvertisingId_.hashCode()) * 31) + (this.limitAdTrackingEnabled_ ? 1231 : 1237)) * 31;
            int i = this.isDeviceInRetailMode_ ? 1231 : 1237;
            PlayLoggingClient.NetworkInfo networkInfo = this.networkInfo;
            int i2 = (hashCode2 + i) * 31;
            int i3 = 0;
            int hashCode3 = i2 + (networkInfo == null ? 0 : networkInfo.hashCode());
            PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo = this.playPassSubscriptionInfo;
            int hashCode4 = ((hashCode3 * 31) + (playPassSubscriptionInfo == null ? 0 : playPassSubscriptionInfo.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i3 = this.unknownFieldData.hashCode();
            }
            return hashCode4 + i3;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            if ((this.bitField0_ & 1) != 0 && (num = this.deviceOrientation_) != null) {
                output.writeInt32(1, num.intValue());
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeBool(2, this.isDeviceInteractive_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeBool(3, this.isAppInForeground_);
            }
            int[] iArr = this.testCode;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.testCode;
                    if (i >= iArr2.length) {
                        break;
                    }
                    output.writeInt32(4, iArr2[i]);
                    i++;
                }
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeString(5, this.androidAdvertisingId_);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeBool(6, this.limitAdTrackingEnabled_);
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeBool(7, this.isDeviceInRetailMode_);
            }
            PlayLoggingClient.NetworkInfo networkInfo = this.networkInfo;
            if (networkInfo != null) {
                output.writeMessageLite(8, networkInfo);
            }
            PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo = this.playPassSubscriptionInfo;
            if (playPassSubscriptionInfo != null) {
                output.writeMessageLite(9, playPassSubscriptionInfo);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int[] iArr;
            Integer num;
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0 && (num = this.deviceOrientation_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(2, this.isDeviceInteractive_);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, this.isAppInForeground_);
            }
            int[] iArr2 = this.testCode;
            if (iArr2 != null && iArr2.length > 0) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    iArr = this.testCode;
                    if (i >= iArr.length) {
                        break;
                    }
                    i2 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr[i]);
                    i++;
                }
                computeSerializedSize = computeSerializedSize + i2 + (iArr.length * 1);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.androidAdvertisingId_);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, this.limitAdTrackingEnabled_);
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(7, this.isDeviceInRetailMode_);
            }
            PlayLoggingClient.NetworkInfo networkInfo = this.networkInfo;
            if (networkInfo != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(8, networkInfo);
            }
            PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo = this.playPassSubscriptionInfo;
            if (playPassSubscriptionInfo != null) {
                return computeSerializedSize + CodedOutputStream.computeMessageSize(9, playPassSubscriptionInfo);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlayCommonInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.bitField0_ |= 1;
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                            this.deviceOrientation_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 1;
                            break;
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                            break;
                        }
                    case 16:
                        this.isDeviceInteractive_ = input.readBool();
                        this.bitField0_ |= 2;
                        break;
                    case 24:
                        this.isAppInForeground_ = input.readBool();
                        this.bitField0_ |= 4;
                        break;
                    case 32:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 32);
                        int[] iArr = this.testCode;
                        int length = iArr == null ? 0 : iArr.length;
                        int i = repeatedFieldArrayLength + length;
                        int[] iArr2 = new int[i];
                        if (length != 0) {
                            System.arraycopy(this.testCode, 0, iArr2, 0, length);
                        }
                        while (length < i - 1) {
                            iArr2[length] = input.readInt32();
                            input.readTag();
                            length++;
                        }
                        iArr2[length] = input.readInt32();
                        this.testCode = iArr2;
                        break;
                    case 34:
                        int pushLimit = input.pushLimit(input.readRawVarint32());
                        int position2 = input.getPosition();
                        int i2 = 0;
                        while (input.getBytesUntilLimit() > 0) {
                            input.readInt32();
                            i2++;
                        }
                        input.rewindToPosition(position2);
                        int[] iArr3 = this.testCode;
                        int length2 = iArr3 == null ? 0 : iArr3.length;
                        int i3 = i2 + length2;
                        int[] iArr4 = new int[i3];
                        if (length2 != 0) {
                            System.arraycopy(this.testCode, 0, iArr4, 0, length2);
                        }
                        while (length2 < i3) {
                            iArr4[length2] = input.readInt32();
                            length2++;
                        }
                        this.testCode = iArr4;
                        input.popLimit(pushLimit);
                        break;
                    case 42:
                        this.androidAdvertisingId_ = input.readString();
                        this.bitField0_ |= 8;
                        break;
                    case 48:
                        this.limitAdTrackingEnabled_ = input.readBool();
                        this.bitField0_ |= 16;
                        break;
                    case 56:
                        this.isDeviceInRetailMode_ = input.readBool();
                        this.bitField0_ |= 32;
                        break;
                    case 66:
                        PlayLoggingClient.NetworkInfo networkInfo = (PlayLoggingClient.NetworkInfo) input.readMessageLite(PlayLoggingClient.NetworkInfo.parser());
                        PlayLoggingClient.NetworkInfo networkInfo2 = this.networkInfo;
                        if (networkInfo2 != null) {
                            networkInfo = networkInfo2.toBuilder().mergeFrom((PlayLoggingClient.NetworkInfo.Builder) networkInfo).build();
                        }
                        this.networkInfo = networkInfo;
                        break;
                    case 74:
                        PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo = (PlayLoggingClient.PlayPassSubscriptionInfo) input.readMessageLite(PlayLoggingClient.PlayPassSubscriptionInfo.parser());
                        PlayLoggingClient.PlayPassSubscriptionInfo playPassSubscriptionInfo2 = this.playPassSubscriptionInfo;
                        if (playPassSubscriptionInfo2 != null) {
                            playPassSubscriptionInfo = playPassSubscriptionInfo2.toBuilder().mergeFrom((PlayLoggingClient.PlayPassSubscriptionInfo.Builder) playPassSubscriptionInfo).build();
                        }
                        this.playPassSubscriptionInfo = playPassSubscriptionInfo;
                        break;
                    default:
                        if (super.storeUnknownField(input, readTag)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class LogResponse extends ExtendableMessageNano<LogResponse> {
        public LogResponse clear() {
            return this;
        }

        @Override
        public LogResponse mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class ClientInfo extends ExtendableMessageNano<ClientInfo> {
        public ClientInfo clear() {
            return this;
        }

        @Override
        public ClientInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class DeviceStatus extends ExtendableMessageNano<DeviceStatus> {
        public DeviceStatus clear() {
            return this;
        }

        @Override
        public DeviceStatus mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class ActiveExperiments extends ExtendableMessageNano<ActiveExperiments> {
        public ActiveExperiments clear() {
            return this;
        }

        @Override
        public ActiveExperiments mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class NetworkInfo extends ExtendableMessageNano<NetworkInfo> {
        public NetworkInfo clear() {
            return this;
        }

        @Override
        public NetworkInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class AndroidClientInfo extends ExtendableMessageNano<AndroidClientInfo> {
        public AndroidClientInfo clear() {
            return this;
        }

        @Override
        public AndroidClientInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class DeviceDistributionAgreement extends ExtendableMessageNano<DeviceDistributionAgreement> {
            public DeviceDistributionAgreement clear() {
                return this;
            }

            @Override
            public DeviceDistributionAgreement mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PairedDeviceType extends ExtendableMessageNano<PairedDeviceType> {
            public PairedDeviceType clear() {
                return this;
            }

            @Override
            public PairedDeviceType mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class PlayPassSubscriptionInfo extends ExtendableMessageNano<PlayPassSubscriptionInfo> {
        public PlayPassSubscriptionInfo clear() {
            return this;
        }

        @Override
        public PlayPassSubscriptionInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
}
