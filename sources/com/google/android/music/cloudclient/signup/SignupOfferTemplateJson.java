package com.google.android.music.cloudclient.signup;

import android.graphics.Color;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.signup.SignupOfferRenderingInstructionsBackgroundColorOverrideJson;
import com.google.android.music.log.Log;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferTemplateJson extends GenericJson {
    @Key("id")
    public String mOfferTemplateId;
    @Key("template")
    public SignupOfferJson mSignupOffer;
    @Key("type")
    public int mType;

    /* loaded from: classes.dex */
    public static class SignupOfferJson extends GenericJson {
        @Key("dual_shared")
        public SignupOfferDualSharedTemplateJson mSignupOfferDualSharedTemplate;
        @Key("error")
        public SignupOfferErrorTemplateJson mSignupOfferErrorTemplateJson;
        @Key("family")
        public SignupOfferFamilyTemplateJson mSignupOfferFamilyTemplate;
        @Key("individual")
        public SignupOfferIndividualTemplateJson mSignupOfferIndividualTemplate;
        @Key("individual_with_extra")
        public SignupOfferIndividualWithExtraTemplateJson mSignupOfferIndividualWithExtraTemplate;
        @Key("list_with_action_button")
        public SignupOfferListWithActionButtonTemplateJson mSignupOfferListWithActionButtonTemplateJson;
        @Key("two_headings_one_action")
        public SignupOfferTwoHeadingsOneActionTemplateJson twoHeadingsOneActionTemplateJson;
    }

    public boolean isValid() {
        SignupOfferJson signupOfferJson = this.mSignupOffer;
        if (signupOfferJson == null) {
            return false;
        }
        switch (this.mType) {
            case 1:
                return signupOfferJson.mSignupOfferIndividualTemplate != null && this.mSignupOffer.mSignupOfferIndividualTemplate.hasValidLinkDetails();
            case 2:
                return signupOfferJson.mSignupOfferIndividualWithExtraTemplate != null && this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.hasValidLinkDetails();
            case 3:
                return signupOfferJson.mSignupOfferDualSharedTemplate != null && this.mSignupOffer.mSignupOfferDualSharedTemplate.hasValidLinkDetails();
            case 4:
                return signupOfferJson.mSignupOfferFamilyTemplate != null && this.mSignupOffer.mSignupOfferFamilyTemplate.hasValidLinkDetails();
            case 5:
                return signupOfferJson.mSignupOfferErrorTemplateJson != null && this.mSignupOffer.mSignupOfferErrorTemplateJson.hasValidErrorMessage();
            case 6:
                return signupOfferJson.mSignupOfferListWithActionButtonTemplateJson != null && this.mSignupOffer.mSignupOfferListWithActionButtonTemplateJson.hasValidLinkDetails();
            case 7:
                return signupOfferJson.twoHeadingsOneActionTemplateJson != null && this.mSignupOffer.twoHeadingsOneActionTemplateJson.hasValidLinkDetails();
            default:
                return false;
        }
    }

    private SignupOfferTemplateHeaderTemplateJson getOfferHeaderJson() {
        if (isValid()) {
            switch (this.mType) {
                case 1:
                    return this.mSignupOffer.mSignupOfferIndividualTemplate.mOfferHeader;
                case 2:
                    return this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.mOfferHeader;
                case 3:
                    return this.mSignupOffer.mSignupOfferDualSharedTemplate.mOfferHeader;
                case 4:
                    return this.mSignupOffer.mSignupOfferFamilyTemplate.mOfferHeader;
                case 5:
                    return this.mSignupOffer.mSignupOfferErrorTemplateJson.offerHeader;
                case 6:
                    return this.mSignupOffer.mSignupOfferListWithActionButtonTemplateJson.offerHeader;
                case 7:
                    return this.mSignupOffer.twoHeadingsOneActionTemplateJson.offerHeader;
                default:
                    return null;
            }
        }
        return null;
    }

    public String getOfferHeaderText() {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null) {
            return offerHeaderJson.mHeaderName;
        }
        return null;
    }

    public List<Integer> getOfferExperimentsIds() {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null) {
            return offerHeaderJson.mExperimentIds;
        }
        return new ArrayList();
    }

    public int getOfferBackgroundColor(int defaultColor) {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null && offerHeaderJson.renderingInstructions != null && offerHeaderJson.renderingInstructions.backgroundColor != null) {
            try {
                return Color.parseColor(offerHeaderJson.renderingInstructions.backgroundColor);
            } catch (IllegalArgumentException e) {
                String valueOf = String.valueOf(offerHeaderJson.renderingInstructions.toString());
                Log.e("SignupOfferTemplateJson", valueOf.length() != 0 ? "Error when parsing the color hex code sent by server. Renderinginstructions: ".concat(valueOf) : new String("Error when parsing the color hex code sent by server. Renderinginstructions: "));
                return defaultColor;
            }
        }
        return defaultColor;
    }

    public ImageRefJson getHeaderImageJson() {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null && offerHeaderJson.renderingInstructions != null) {
            return offerHeaderJson.renderingInstructions.imageRef;
        }
        return null;
    }

    public ImageRefJson getHeaderBackgroundImageJson() {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null && offerHeaderJson.renderingInstructions != null) {
            return offerHeaderJson.renderingInstructions.bgImageRef;
        }
        return null;
    }

    public SignupOfferRenderingInstructionsBackgroundColorOverrideJson.ColorOverride getBackgroundColorOverride() {
        SignupOfferTemplateHeaderTemplateJson offerHeaderJson = getOfferHeaderJson();
        if (offerHeaderJson != null && offerHeaderJson.renderingInstructions != null && offerHeaderJson.renderingInstructions.backgroundOverride != null) {
            return offerHeaderJson.renderingInstructions.backgroundOverride.override;
        }
        return null;
    }

    public String getOfferTitle() {
        if (isValid()) {
            int i = this.mType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                return null;
                            }
                            return this.mSignupOffer.mSignupOfferListWithActionButtonTemplateJson.offerTitle;
                        }
                        return this.mSignupOffer.mSignupOfferFamilyTemplate.mFamilyOffer.mOfferTitle;
                    }
                    return this.mSignupOffer.mSignupOfferDualSharedTemplate.mOfferMessages.mOfferTitle;
                }
                return this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.mOfferMessages.mOfferTitle;
            }
            return this.mSignupOffer.mSignupOfferIndividualTemplate.mOfferMessages.mOfferTitle;
        }
        return null;
    }

    public String getOfferSubTitle() {
        if (isValid()) {
            int i = this.mType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return this.mSignupOffer.mSignupOfferFamilyTemplate.mFamilyOffer.mOfferSubTitle;
                    }
                    return this.mSignupOffer.mSignupOfferDualSharedTemplate.mOfferMessages.mOfferSubTitle;
                }
                return this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.mOfferMessages.mOfferSubTitle;
            }
            return this.mSignupOffer.mSignupOfferIndividualTemplate.mOfferMessages.mOfferSubTitle;
        }
        return null;
    }

    public String getOfferShortBody() {
        if (isValid()) {
            int i = this.mType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.mSignupOffer.mSignupOfferDualSharedTemplate.mOfferMessages.mOfferShortBody;
                }
                return this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.mOfferMessages.mOfferShortBody;
            }
            return this.mSignupOffer.mSignupOfferIndividualTemplate.mOfferMessages.mOfferShortBody;
        }
        return null;
    }

    public String getOfferLongBody() {
        if (isValid()) {
            int i = this.mType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.mSignupOffer.mSignupOfferDualSharedTemplate.mOfferMessages.mOfferLongBody;
                }
                return this.mSignupOffer.mSignupOfferIndividualWithExtraTemplate.mOfferMessages.mOfferLongBody;
            }
            return this.mSignupOffer.mSignupOfferIndividualTemplate.mOfferMessages.mOfferLongBody;
        }
        return null;
    }
}
