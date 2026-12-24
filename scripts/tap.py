import re, subprocess, sys

def dump():
    subprocess.run(['adb', 'shell', 'uiautomator', 'dump', '/sdcard/ui.xml'],
                   capture_output=True)
    return subprocess.run(['adb', 'shell', 'cat', '/sdcard/ui.xml'],
                          capture_output=True, text=True).stdout

def tap(label):
    xml = dump()
    for attr in ('text', 'content-desc'):
        m = re.search(attr + '="' + re.escape(label) + r'"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', xml)
        if m:
            x = (int(m.group(1)) + int(m.group(3))) // 2
            y = (int(m.group(2)) + int(m.group(4))) // 2
            print('tap', label, x, y)
            subprocess.run(['adb', 'shell', 'input', 'tap', str(x), str(y)])
            return 0
    print('NOTFOUND', label)
    return 1

if __name__ == '__main__':
    sys.exit(tap(sys.argv[1]))
