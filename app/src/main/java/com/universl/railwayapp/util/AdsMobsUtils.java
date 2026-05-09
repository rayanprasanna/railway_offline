package com.universl.railwayapp.util;
import android.content.Context;
import android.view.View;


import com.google.android.ads.nativetemplates.NativeTemplateStyle;
import com.google.android.ads.nativetemplates.TemplateView;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.universl.railwayapp.R;

public class AdsMobsUtils {
    private static AdsMobsUtils adsMobsUtils;
    private Context context;
    private AdsMobsUtils(Context context){
        this.context = context;
        MobileAds.initialize(context, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
    }
    public enum AsdType{
        BANNER,NATIVE
    }

    public static AdsMobsUtils getInstance(Context context){
        return adsMobsUtils = adsMobsUtils ==null ? new AdsMobsUtils(context):adsMobsUtils;
    }
    public void loadAds(AsdType type, View viewById){
        switch (type){
            case BANNER:{
                AdView mAdView = (AdView) viewById;
                AdRequest adRequest = new AdRequest.Builder().build();
                mAdView.loadAd(adRequest);
            } break;
            case NATIVE:{
                AdLoader adLoader = new AdLoader.Builder(context, context.getString(R.string.native_ad_id))
                        .forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                            @Override
                            public void onNativeAdLoaded(NativeAd nativeAd) {
                                NativeTemplateStyle styles = new
                                        NativeTemplateStyle.Builder().withMainBackgroundColor(null).build();
                                TemplateView template = (TemplateView) viewById;
                                template.setStyles(styles);
                                template.setNativeAd(nativeAd);
                            }
                        })
                        .build();

                adLoader.loadAd(new AdRequest.Builder().build());
            }break;
        }
    }
}
