
package com.bondhubazar.profile.bondhuprofile;

// Android Context ব্যবহার করার জন্য
import android.content.Context;

// App Inventor Extension-এর প্রয়োজনীয় ক্লাস
import com.google.appinventor.components.annotations.Extension;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;

// Extension-এর পরিচয়
@Extension(
    description = "Bondhu Bazar User Profile Manager"
)

public class BondhuProfile extends AndroidNonvisibleComponent {

    // অ্যাপের Context
    private Context context;

    // প্রোফাইলের নাম
    private String profileName = "";

    // মোবাইল নম্বর
    private String phoneNumber = "";

    // প্রোফাইল ছবির লোকাল পাথ
    private String profileImagePath = "";

    // Constructor
    public BondhuProfile(ComponentContainer container) {

        super(container.$form());

        // Context সংগ্রহ
        context = container.$context();
    }

    // =================================
    // ১. সম্পূর্ণ Profile সেট করা
    // =================================

    @SimpleFunction(
        description = "Set user profile information"
    )
    public void SetProfile(
        String name,
        String phone,
        String imagePath
    ) {

        profileName = name;
        phoneNumber = phone;
        profileImagePath = imagePath;

        // Profile পরিবর্তনের Event
        ProfileUpdated(
            profileName,
            phoneNumber,
            profileImagePath
        );
    }

    // =================================
    // ২. নাম পরিবর্তন
    // =================================

    @SimpleFunction(
        description = "Change profile name"
    )
    public void SetName(String name) {

        profileName = name;

        ProfileUpdated(
            profileName,
            phoneNumber,
            profileImagePath
        );
    }

    // =================================
    // ৩. মোবাইল নম্বর পরিবর্তন
    // =================================

    @SimpleFunction(
        description = "Change mobile number"
    )
    public void SetPhone(String phone) {

        phoneNumber = phone;

        ProfileUpdated(
            profileName,
            phoneNumber,
            profileImagePath
        );
    }

    // =================================
    // ৪. Profile Image Path পরিবর্তন
    // =================================

    @SimpleFunction(
        description = "Set profile image file path"
    )
    public void SetImagePath(String imagePath) {

        profileImagePath = imagePath;

        ProfileUpdated(
            profileName,
            phoneNumber,
            profileImagePath
        );
    }

    // =================================
    // ৫. নাম পাওয়া
    // =================================

    @SimpleFunction(
        description = "Get profile name"
    )
    public String GetName() {

        return profileName;
    }

    // =================================
    // ৬. ফোন নম্বর পাওয়া
    // =================================

    @SimpleFunction(
        description = "Get profile phone number"
    )
    public String GetPhone() {

        return phoneNumber;
    }

    // =================================
    // ৭. ছবির Path পাওয়া
    // =================================

    @SimpleFunction(
        description = "Get profile image path"
    )
    public String GetImagePath() {

        return profileImagePath;
    }

    // =================================
    // ৮. Profile আছে কি না পরীক্ষা
    // =================================

    @SimpleFunction(
        description = "Check whether profile name exists"
    )
    public boolean HasProfile() {

        return !profileName.trim().isEmpty();
    }

    // =================================
    // ৯. Profile মুছে ফেলা
    // =================================

    @SimpleFunction(
        description = "Clear profile information"
    )
    public void ClearProfile() {

        profileName = "";
        phoneNumber = "";
        profileImagePath = "";

        ProfileCleared();
    }

    // =================================
    // ১০. Profile Updated Event
    // =================================

    @SimpleEvent(
        description = "Triggered when profile changes"
    )
    public void ProfileUpdated(
        String name,
        String phone,
        String imagePath
    ) {

        EventDispatcher.dispatchEvent(
            this,
            "ProfileUpdated",
            name,
            phone,
            imagePath
        );
    }

    // =================================
    // ১১. Profile Cleared Event
    // =================================

    @SimpleEvent(
        description = "Triggered when profile is cleared"
    )
    public void ProfileCleared() {

        EventDispatcher.dispatchEvent(
            this,
            "ProfileCleared"
        );
    }
}
